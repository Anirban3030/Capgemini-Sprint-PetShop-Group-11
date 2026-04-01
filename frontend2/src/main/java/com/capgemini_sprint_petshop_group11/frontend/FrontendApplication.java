package com.capgemini_sprint_petshop_group11.frontend;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.http.client.BufferingClientHttpRequestFactory;
import org.springframework.http.client.ClientHttpRequestFactory;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.client.RestTemplate;
import java.net.HttpURLConnection;
import java.io.IOException;

@SpringBootApplication
public class FrontendApplication {
    public static void main(String[] args) {
        SpringApplication.run(FrontendApplication.class, args);
    }

    @Bean
    public RestTemplate restTemplate() {
        // Create a custom SimpleClientHttpRequestFactory that allows PATCH
        SimpleClientHttpRequestFactory factory = new SimpleClientHttpRequestFactory() {
            @Override
            protected void prepareConnection(HttpURLConnection connection, String httpMethod) throws IOException {
                super.prepareConnection(connection, httpMethod);
                // Force allow all HTTP methods including PATCH
                try {
                    connection.setRequestMethod(httpMethod);
                } catch (Exception e) {
                    // If setting fails, try reflection approach
                    try {
                        java.lang.reflect.Field methodsField = HttpURLConnection.class.getDeclaredField("methods");
                        methodsField.setAccessible(true);
                        String[] methods = (String[]) methodsField.get(null);
                        java.util.List<String> methodsList = new java.util.ArrayList<>(java.util.Arrays.asList(methods));
                        if (!methodsList.contains(httpMethod)) {
                            methodsList.add(httpMethod);
                            String[] newMethods = methodsList.toArray(new String[0]);
                            methodsField.set(null, newMethods);
                        }
                    } catch (Exception ex) {
                        // Silently fail, PATCH should work with standard implementation
                    }
                }
            }
        };
        ClientHttpRequestFactory bufferingFactory = new BufferingClientHttpRequestFactory(factory);
        return new RestTemplate(bufferingFactory);
    }
}


