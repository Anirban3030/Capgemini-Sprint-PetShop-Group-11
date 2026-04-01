package com.capgemini_sprint_petshop_group11.frontend.service;

import com.capgemini_sprint_petshop_group11.frontend.model.EndpointInfo;
import com.capgemini_sprint_petshop_group11.frontend.model.EndpointParam;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.HashMap;
import java.util.Map;

import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class APIservice {

    private final RestTemplate restTemplate;
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Value("${backend.api.url}")
    private String backendUrl;

    public APIservice(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public String executeEndpoint(EndpointInfo info, Map<String, String> formData) {
         HttpMethod method = HttpMethod.valueOf(info.getMethod().toUpperCase());

         // DEBUG: Log incoming form data
         System.out.println("=== DEBUG: executeEndpoint called ===");
         System.out.println("Endpoint: " + info.getUrlPattern());
         System.out.println("Method: " + method);
         System.out.println("Form Data Received: " + formData);

         // 1. Resolve path variables — skip if value is blank
         String resolvedUrl = info.getUrlPattern();
         for (EndpointParam p : info.getParams()) {
             if (p.isPathVariable()) {
                 String val = formData.getOrDefault(p.getName(), "").trim();
                 if (val.isEmpty()) {
                     return "Error: path variable '" + p.getName() + "' is required but was not provided.";
                 }
                 resolvedUrl = resolvedUrl.replace("{" + p.getName() + "}", val);
             }
         }

         // 2. Collect non-path params
         Map<String, Object> payload = new HashMap<>();
         for (EndpointParam p : info.getParams()) {
             if (!p.isPathVariable()) {
                 String val = formData.get(p.getName());
                 System.out.println("Param: " + p.getName() + " => " + val);
                 if (val != null && !val.trim().isEmpty()) {
                     payload.put(p.getName(), castValue(p, val.trim()));
                 }
             }
         }
         System.out.println("Final Payload: " + payload);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<?> requestEntity;
        String finalUrl;

        // 3. GET/DELETE → query params via UriComponentsBuilder (handles encoding)
         //    POST/PUT/PATCH → JSON body
         if (method == HttpMethod.GET || method == HttpMethod.DELETE) {
             UriComponentsBuilder builder = UriComponentsBuilder
                     .fromHttpUrl(backendUrl + resolvedUrl);
             for (Map.Entry<String, Object> e : payload.entrySet()) {
                 builder.queryParam(e.getKey(), e.getValue());
             }
             finalUrl = builder.toUriString();
             System.out.println("Final URL (GET): " + finalUrl);
             requestEntity = new HttpEntity<>(headers);
         } else {
             finalUrl = backendUrl + resolvedUrl;
             System.out.println("Final URL (POST/PUT/PATCH): " + finalUrl);
             System.out.println("Request Body: " + payload);
             requestEntity = new HttpEntity<>(payload, headers);
         }



        try {
            ResponseEntity<String> response = restTemplate.exchange(
                    finalUrl, method, requestEntity, String.class);

            // Pretty print the JSON response
            String body = response.getBody();
            if (body != null && (body.startsWith("{") || body.startsWith("["))) {
                try {
                    Object json = objectMapper.readValue(body, Object.class);
                    return objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(json);
                } catch (Exception ignored) {
                    return body;
                }
            }
            return body;

        } catch (HttpClientErrorException | HttpServerErrorException e) {
            return "Status Code: " + e.getStatusCode() + "\n\nResponse:\n" + e.getResponseBodyAsString();
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }

    private Object castValue(EndpointParam p, String val) {
        if ("number".equals(p.getType())) {
            try {
                // Try to parse as number
                if (val.contains(".")) {
                    // If it has decimal, parse as Double
                    double doubleVal = Double.parseDouble(val);
                    // If it's a whole number, convert to Long to avoid ".0" in query params
                    if (doubleVal == (long) doubleVal) {
                        return (long) doubleVal;
                    }
                    return doubleVal;
                } else {
                    // No decimal, parse as Long
                    return Long.parseLong(val);
                }
            } catch (NumberFormatException e) {
                return val;
            }
        } else if ("boolean".equals(p.getType())) {
            return "true".equalsIgnoreCase(val) || "yes".equalsIgnoreCase(val) || "1".equals(val);
        }
        return val;
    }
}