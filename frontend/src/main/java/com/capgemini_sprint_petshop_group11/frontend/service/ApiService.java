package com.capgemini_sprint_petshop_group11.frontend.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

@Service
public class ApiService {

    private final String BASE_URL = "http://localhost:8082/api";

    @Autowired
    private RestTemplate restTemplate;

    // -- Member 1 --
    public List<?> getPets() {
        return restTemplate.getForObject(BASE_URL + "/pets", List.class);
    }
    public Map<?, ?> getPet(Long id) {
        return restTemplate.getForObject(BASE_URL + "/pets/" + id, Map.class);
    }
    public List<?> getPetsByCategory(String name) {
        return restTemplate.getForObject(BASE_URL + "/pets/category/" + name, List.class);
    }
    public List<?> getPetsByBreed(String breed) {
        return restTemplate.getForObject(BASE_URL + "/pets/search/breed?breed=" + breed, List.class);
    }
    public List<?> getPetsByAge(Integer age) {
        return restTemplate.getForObject(BASE_URL + "/pets/search/age?age=" + age, List.class);
    }
    public void addPet(Map<String, Object> payload) {
        restTemplate.postForObject(BASE_URL + "/pets", payload, Map.class);
    }
    public List<?> getAllCategories() {
        return restTemplate.getForObject(BASE_URL + "/categories", List.class);
    }
    public Map<?, ?> getCategoryById(Long id) {
        return restTemplate.getForObject(BASE_URL + "/categories/" + id, Map.class);
    }

    // -- Member 2 --
    public List<?> getCustomers() {
        return restTemplate.getForObject(BASE_URL + "/customers", List.class);
    }
    public Map<?, ?> getCustomer(Long id) {
        return restTemplate.getForObject(BASE_URL + "/customers/" + id, Map.class);
    }
    
    public List<?> getAddresses() {
        return restTemplate.getForObject(BASE_URL + "/addresses", List.class);
    }
    public List<?> getEmployeesByFirstName(String name) {
        return restTemplate.getForObject(BASE_URL + "/employees/search/firstName?name=" + name, List.class);
    }
    public List<?> getEmployeesByLastName(String name) {
        return restTemplate.getForObject(BASE_URL + "/employees/search/lastName?name=" + name, List.class);
    }
    public List<?> getEmployeesByEmail(String email) {
        return restTemplate.getForObject(BASE_URL + "/employees/search/email?email=" + email, List.class);
    }
    public List<?> getEmployeesByPhone(String phone) {
        return restTemplate.getForObject(BASE_URL + "/employees/search/phone?phone=" + phone, List.class);
    }
    
    public List<?> getAddressesByStreet(String street) {
        return restTemplate.getForObject(BASE_URL + "/addresses/search/street?street=" + street, List.class);
    }
    public List<?> getAddressesByCity(String city) {
        return restTemplate.getForObject(BASE_URL + "/addresses/search/city?city=" + city, List.class);
    }
    public List<?> getAddressesByState(String state) {
        return restTemplate.getForObject(BASE_URL + "/addresses/search/state?state=" + state, List.class);
    }
    public List<?> getAddressesByZipcode(String zipcode) {
        return restTemplate.getForObject(BASE_URL + "/addresses/search/zipcode?zipcode=" + zipcode, List.class);
    }

    // -- Member 3 --
    public List<?> getCustomerTransactions(Long id) {
        return restTemplate.getForObject(BASE_URL + "/transactions/customer/" + id, List.class);
    }
    public List<?> getAllTransactions() {
        return restTemplate.getForObject(BASE_URL + "/transactions", List.class);
    }
    
    public List<?> getTransactionsByStatus(String status) {
        return restTemplate.getForObject(BASE_URL + "/transactions/search/status?status=" + status, List.class);
    }
    public List<?> getTransactionsByPet(Long petId) {
        return restTemplate.getForObject(BASE_URL + "/transactions/search/pet?petId=" + petId, List.class);
    }
    public List<?> getTransactionsByDate(String date) {
        return restTemplate.getForObject(BASE_URL + "/transactions/search/date?date=" + date, List.class);
    }
    
    public List<?> getCustomersByFirstName(String name) {
        return restTemplate.getForObject(BASE_URL + "/customers/search/firstName?name=" + name, List.class);
    }
    public List<?> getCustomersByLastName(String name) {
        return restTemplate.getForObject(BASE_URL + "/customers/search/lastName?name=" + name, List.class);
    }
    public List<?> getCustomersByEmail(String email) {
        return restTemplate.getForObject(BASE_URL + "/customers/search/email?email=" + email, List.class);
    }
    public List<?> getCustomersByPhone(String phone) {
        return restTemplate.getForObject(BASE_URL + "/customers/search/phone?phone=" + phone, List.class);
    }

    // -- Member 4 --
    public List<?> getPetVaccinations(Long id) {
        Map<?, ?> services = restTemplate.getForObject(BASE_URL + "/pets/" + id + "/services", Map.class);
        return services != null ? (List<?>) services.get("vaccinations") : null;
    }
    public List<?> getAllVaccinations() {
        return restTemplate.getForObject(BASE_URL + "/vaccinations", List.class);
    }
    public void addVaccination(Map<String, Object> payload) {
        restTemplate.postForObject(BASE_URL + "/vaccinations", payload, Map.class);
    }
    
    public List<?> getVaccinationsByName(String name) {
        return restTemplate.getForObject(BASE_URL + "/vaccinations/search/name?name=" + name, List.class);
    }
    public List<?> getVaccinationsByAvailability(Boolean available) {
        return restTemplate.getForObject(BASE_URL + "/vaccinations/search/availability?available=" + available, List.class);
    }
    
    public List<?> getPetFoodByName(String name) {
        return restTemplate.getForObject(BASE_URL + "/pet-food/search/name?name=" + name, List.class);
    }
    public List<?> getPetFoodByBrand(String brand) {
        return restTemplate.getForObject(BASE_URL + "/pet-food/search/brand?brand=" + brand, List.class);
    }
    public List<?> getPetFoodByType(String type) {
        return restTemplate.getForObject(BASE_URL + "/pet-food/search/type?type=" + type, List.class);
    }
    public List<?> getPetFoodByQuantity(Integer quantity) {
        return restTemplate.getForObject(BASE_URL + "/pet-food/search/quantity?quantity=" + quantity, List.class);
    }

    // -- Member 5 --
    public List<?> getAllGroomingServices() {
        return restTemplate.getForObject(BASE_URL + "/grooming-services", List.class);
    }
    public void addGroomingService(Map<String, Object> payload) {
        restTemplate.postForObject(BASE_URL + "/grooming-services", payload, Map.class);
    }
    public List<?> getGroomingServicesByName(String name) {
        return restTemplate.getForObject(BASE_URL + "/grooming-services/search/name?name=" + name, List.class);
    }
    public List<?> getGroomingServicesByPrice(Double price) {
        return restTemplate.getForObject(BASE_URL + "/grooming-services/search/price?price=" + price, List.class);
    }
    public List<?> getGroomingServicesByAvailability(Boolean availability) {
        return restTemplate.getForObject(BASE_URL + "/grooming-services/search/availability?available=" + availability, List.class);
    }
    
    public List<?> getSuppliersByName(String name) {
        List<Map<String, Object>> list = restTemplate.getForObject(BASE_URL + "/suppliers/search/name?name=" + name, List.class);
        if (list != null) list.forEach(this::formatSupplierAddress);
        return list;
    }
    public List<?> getSuppliersByContactPerson(String contactPerson) {
        List<Map<String, Object>> list = restTemplate.getForObject(BASE_URL + "/suppliers/search/contactPerson?contactPerson=" + contactPerson, List.class);
        if (list != null) list.forEach(this::formatSupplierAddress);
        return list;
    }
    public List<?> getSuppliersByPhone(String phone) {
        List<Map<String, Object>> list = restTemplate.getForObject(BASE_URL + "/suppliers/search/phone?phone=" + phone, List.class);
        if (list != null) list.forEach(this::formatSupplierAddress);
        return list;
    }
    public List<?> getSuppliersByEmail(String email) {
        List<Map<String, Object>> list = restTemplate.getForObject(BASE_URL + "/suppliers/search/email?email=" + email, List.class);
        if (list != null) list.forEach(this::formatSupplierAddress);
        return list;
    }

    public List<?> getFood() {
        return restTemplate.getForObject(BASE_URL + "/pet-food", List.class);
    }
    public List<?> getSuppliers() {
        List<Map<String, Object>> list = restTemplate.getForObject(BASE_URL + "/suppliers", List.class);
        if (list != null) {
            list.forEach(this::formatSupplierAddress);
        }
        return list;
    }
    public List<?> getEmployees() {
        return restTemplate.getForObject(BASE_URL + "/employees", List.class);
    }
    public Map<?, ?> getFood(Long id) {
        return restTemplate.getForObject(BASE_URL + "/pet-food/" + id, Map.class);
    }
    public Map<?, ?> getSupplier(Long id) {
        Map<String, Object> supplier = restTemplate.getForObject(BASE_URL + "/suppliers/" + id, Map.class);
        if (supplier != null) {
            formatSupplierAddress(supplier);
        }
        return supplier;
    }
    public Map<?, ?> getEmployee(Long id) {
        return restTemplate.getForObject(BASE_URL + "/employees/" + id, Map.class);
    }
    public void addPetFood(Map<String, Object> payload) {
        restTemplate.postForObject(BASE_URL + "/pet-food", payload, Map.class);
    }
    public void addSupplier(Map<String, Object> payload) {
        restTemplate.postForObject(BASE_URL + "/suppliers", payload, Map.class);
    }

    // -- Update (PUT) methods --
    public void updatePet(Long id, Map<String, Object> payload) {
        restTemplate.put(BASE_URL + "/pets/" + id, payload);
    }
    public void addEmployee(Map<String, Object> payload) {
        restTemplate.postForObject(BASE_URL + "/employees", payload, Map.class);
    }
    public void updateEmployee(Long id, Map<String, Object> payload) {
        restTemplate.put(BASE_URL + "/employees/" + id, payload);
    }
    public void addAddress(Map<String, Object> payload) {
        restTemplate.postForObject(BASE_URL + "/addresses", payload, Map.class);
    }
    public void updateAddress(Long id, Map<String, Object> payload) {
        restTemplate.put(BASE_URL + "/addresses/" + id, payload);
    }
    public void addCustomer(Map<String, Object> payload) {
        restTemplate.postForObject(BASE_URL + "/customers", payload, Map.class);
    }
    public void updateCustomer(Long id, Map<String, Object> payload) {
        restTemplate.put(BASE_URL + "/customers/" + id, payload);
    }
    public void addTransaction(Map<String, Object> payload) {
        restTemplate.postForObject(BASE_URL + "/transactions", payload, Map.class);
    }
    public void updateTransaction(Long id, Map<String, Object> payload) {
        restTemplate.put(BASE_URL + "/transactions/" + id, payload);
    }
    public void updateVaccination(Long id, Map<String, Object> payload) {
        restTemplate.put(BASE_URL + "/vaccinations/" + id, payload);
    }
    public void updatePetFood(Long id, Map<String, Object> payload) {
        restTemplate.put(BASE_URL + "/pet-food/" + id, payload);
    }
    public void updateGroomingService(Long id, Map<String, Object> payload) {
        restTemplate.put(BASE_URL + "/grooming-services/" + id, payload);
    }
    public void updateSupplier(Long id, Map<String, Object> payload) {
        restTemplate.put(BASE_URL + "/suppliers/" + id, payload);
    }
    public void addCategory(Map<String, Object> payload) {
        restTemplate.postForObject(BASE_URL + "/categories", payload, Map.class);
    }
    public void updateCategory(Long id, Map<String, Object> payload) {
        restTemplate.put(BASE_URL + "/categories/" + id, payload);
    }

    // -- Product-Customer cross-search --
    public List<?> getCustomersByProductName(String productName) {
        return restTemplate.getForObject(BASE_URL + "/transactions/search/by-product?name=" + productName, List.class);
    }
    public List<?> getProductsByCustomerName(String customerName) {
        return restTemplate.getForObject(BASE_URL + "/transactions/search/by-customer?name=" + customerName, List.class);
    }

    // -- Pagination methods --
    public Map<?, ?> getPaginated(String entity, int page, int size, String sortField, String sortDir,
                                   String filterField, String filterOp, String filterValue) {
        String url = BASE_URL + "/" + entity + "/page?page=" + page + "&size=" + size + "&sortField=" + sortField + "&sortDir=" + sortDir;
        if (filterField != null && !filterField.isBlank() && filterValue != null && !filterValue.isBlank()) {
            url += "&filterField=" + filterField + "&filterOp=" + (filterOp != null ? filterOp : "eq") + "&filterValue=" + filterValue;
        }
        return restTemplate.getForObject(url, Map.class);
    }

    @SuppressWarnings("unchecked")
    private void formatSupplierAddress(Map<String, Object> item) {
        if (item.containsKey("address") && item.get("address") instanceof Map) {
            Map<String, Object> address = (Map<String, Object>) item.get("address");
            String street = address.get("street") != null ? address.get("street").toString() : "";
            String city = address.get("city") != null ? address.get("city").toString() : "";
            String state = address.get("state") != null ? address.get("state").toString() : "";
            String zipCode = address.get("zipCode") != null ? address.get("zipCode").toString() : "";
            
            String formatted = String.format("%s, %s, %s %s", street, city, state, zipCode).trim();
            formatted = formatted.replaceAll("^[,\\s]+|[,\\s]+$", "").replaceAll(",\\s*,", ", ").replaceAll("\\s+", " ").trim();
            if (formatted.isEmpty() || formatted.equals(",")) {
                formatted = "No Address Provided";
            }
            item.put("address", formatted);
        }
    }
}
