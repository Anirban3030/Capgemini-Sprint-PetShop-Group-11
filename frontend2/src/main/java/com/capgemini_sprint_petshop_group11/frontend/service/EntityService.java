package com.capgemini_sprint_petshop_group11.frontend.service;

import com.capgemini_sprint_petshop_group11.frontend.model.EndpointInfo;
import com.capgemini_sprint_petshop_group11.frontend.model.EndpointParam;
import com.capgemini_sprint_petshop_group11.frontend.model.EntityGroup;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class EntityService {

        public EntityGroup getEntityGroup(String entityId) {
                return switch (entityId) {
                        case "pets" -> buildPets();
                        case "categories" -> buildCategories();
                        case "employees" -> buildEmployees();
                        case "addresses" -> buildAddresses();
                        case "customers" -> buildCustomers();
                        case "transactions" -> buildTransactions();
                        case "vaccinations" -> buildVaccinations();
                        case "petfoods" -> buildPetFoods();
                        case "groomingservices" -> buildGroomingServices();
                        case "suppliers" -> buildSuppliers();
                        default -> buildGeneric(entityId);
                };
        }

        // ─────────────────────────────────────────────
        // PETS (backend: /pets)
        // ─────────────────────────────────────────────
        private EntityGroup buildPets() {
                List<EndpointInfo> eps = new ArrayList<>();

                eps.add(ep("get-all", "Get All Pets", "GET", "/api/pets"));

                eps.add(ep("get-by-id", "Get Pet by ID", "GET", "/api/pets/{id}",
                                param("id", "number", true, true)));

                eps.add(ep("search-category", "Get Pets by Category", "GET", "/api/pets/category/{name}",
                                param("name", "text", true, true)));

                eps.add(ep("search-breed", "Search by Breed", "GET", "/api/pets/search/breed",
                                param("breed", "text", true, false)));

                eps.add(ep("search-age", "Search by Age", "GET", "/api/pets/search/age",
                                param("age", "number", true, false)));

                eps.add(ep("get-services", "Get Pet Services", "GET", "/api/pets/{id}/services",
                                param("id", "number", true, true)));

                eps.add(ep("create", "Add Pet", "POST", "/api/pets",
                                param("name", "text", true, false),
                                param("breed", "text", false, false),
                                param("age", "number", false, false),
                                param("price", "number", false, false),
                                param("categoryId", "number", true, false),
                                param("description", "text", false, false),
                                param("imageUrl", "text", false, false)));

                eps.add(ep("update", "Update Pet", "PUT", "/api/pets/{id}",
                                param("id", "number", true, true),
                                param("name", "text", false, false),
                                param("breed", "text", false, false),
                                param("age", "number", false, false),
                                param("price", "number", false, false),
                                param("categoryId", "number", false, false),
                                param("description", "text", false, false),
                                param("imageUrl", "text", false, false)));

                eps.add(ep("patch", "Partial Update Pet", "PATCH", "/api/pets/{id}",
                                param("id", "number", true, true),
                                param("name", "text", false, false),
                                param("breed", "text", false, false),
                                param("age", "number", false, false),
                                param("price", "number", false, false),
                                param("categoryId", "number", false, false),
                                param("description", "text", false, false),
                                param("imageUrl", "text", false, false)));

                eps.add(ep("update-price", "Update Pet Price", "PATCH", "/api/pets/{id}/price",
                                param("id", "number", true, true),
                                param("price", "number", true, false)));

                return new EntityGroup("pets", "Pets", eps);
        }

        // ─────────────────────────────────────────────
        // CATEGORIES (backend: /categories)
        // ─────────────────────────────────────────────
        private EntityGroup buildCategories() {
                List<EndpointInfo> eps = new ArrayList<>();

                eps.add(ep("get-all", "Get All Categories", "GET", "/api/categories"));

                eps.add(ep("get-by-id", "Get Category by ID", "GET", "/api/categories/{id}",
                                param("id", "number", true, true)));

                eps.add(ep("create", "Add Category", "POST", "/api/categories",
                                param("name", "text", true, false),
                                param("description", "text", false, false)));

                eps.add(ep("update", "Update Category", "PUT", "/api/categories/{id}",
                                param("id", "number", true, true),
                                param("name", "text", false, false),
                                param("description", "text", false, false)));

                eps.add(ep("patch", "Partial Update Category", "PATCH", "/api/categories/{id}",
                                param("id", "number", true, true),
                                param("name", "text", false, false),
                                param("description", "text", false, false)));

                return new EntityGroup("categories", "Categories", eps);
        }

        // ─────────────────────────────────────────────
        // EMPLOYEES (backend: /employees)
        // ─────────────────────────────────────────────
        private EntityGroup buildEmployees() {
                List<EndpointInfo> eps = new ArrayList<>();

                eps.add(ep("get-all", "Get All Employees", "GET", "/api/employees"));

                eps.add(ep("get-by-id", "Get Employee by ID", "GET", "/api/employees/{id}",
                                param("id", "number", true, true)));

                // FIXED: was /api/employees/firstName — backend expects /search/firstName
                eps.add(ep("search-fname", "Search by First Name", "GET", "/api/employees/search/firstName",
                                param("firstName", "text", true, false)));

                eps.add(ep("search-lname", "Search by Last Name", "GET", "/api/employees/search/lastName",
                                param("lastName", "text", true, false)));

                eps.add(ep("search-email", "Search by Email", "GET", "/api/employees/search/email",
                                param("email", "text", true, false)));

                eps.add(ep("search-phone", "Search by Phone", "GET", "/api/employees/search/phone",
                                param("phoneNumber", "text", true, false)));

                eps.add(ep("search-addr-street", "Search by Address Street", "GET",
                                "/api/employees/search/address/street",
                                param("street", "text", true, false)));

                eps.add(ep("search-addr-city", "Search by Address City", "GET", "/api/employees/search/address/city",
                                param("city", "text", true, false)));

                eps.add(ep("search-addr-state", "Search by Address State", "GET", "/api/employees/search/address/state",
                                param("state", "text", true, false)));

                eps.add(ep("search-addr-zip", "Search by Address Zipcode", "GET",
                                "/api/employees/search/address/zipcode",
                                param("zipCode", "text", true, false)));

                eps.add(ep("create", "Add Employee", "POST", "/api/employees",
                                param("firstName", "text", true, false),
                                param("lastName", "text", true, false),
                                param("email", "text", true, false),
                                param("position", "text", false, false),
                                param("phoneNumber", "text", false, false)));

                eps.add(ep("update", "Update Employee", "PUT", "/api/employees/{id}",
                                param("id", "number", true, true),
                                param("firstName", "text", false, false),
                                param("lastName", "text", false, false),
                                param("email", "text", false, false),
                                param("position", "text", false, false),
                                param("phoneNumber", "text", false, false)));

                eps.add(ep("patch", "Partial Update Employee", "PATCH", "/api/employees/{id}",
                                param("id", "number", true, true),
                                param("firstName", "text", false, false),
                                param("lastName", "text", false, false),
                                param("email", "text", false, false),
                                param("position", "text", false, false)));

                return new EntityGroup("employees", "Employees", eps);
        }

        // ─────────────────────────────────────────────
        // ADDRESSES (backend: /addresses)
        // ─────────────────────────────────────────────
        private EntityGroup buildAddresses() {
                List<EndpointInfo> eps = new ArrayList<>();

                eps.add(ep("get-all", "Get All Addresses", "GET", "/api/addresses"));

                eps.add(ep("get-by-id", "Get Address by ID", "GET", "/api/addresses/{id}",
                                param("id", "number", true, true)));

                // FIXED: was /api/addresses/street — backend expects /search/street
                eps.add(ep("search-street", "Search by Street", "GET", "/api/addresses/search/street",
                                param("street", "text", true, false)));

                eps.add(ep("search-city", "Search by City", "GET", "/api/addresses/search/city",
                                param("city", "text", true, false)));

                eps.add(ep("search-state", "Search by State", "GET", "/api/addresses/search/state",
                                param("state", "text", true, false)));

                eps.add(ep("search-zipcode", "Search by Zipcode", "GET", "/api/addresses/search/zipcode",
                                param("zipCode", "text", true, false)));

                eps.add(ep("create", "Add Address", "POST", "/api/addresses",
                                param("street", "text", true, false),
                                param("city", "text", true, false),
                                param("state", "text", true, false),
                                param("zipCode", "text", true, false)));

                eps.add(ep("update", "Update Address", "PUT", "/api/addresses/{id}",
                                param("id", "number", true, true),
                                param("street", "text", false, false),
                                param("city", "text", false, false),
                                param("state", "text", false, false),
                                param("zipCode", "text", false, false)));

                eps.add(ep("patch", "Partial Update Address", "PATCH", "/api/addresses/{id}",
                                param("id", "number", true, true),
                                param("street", "text", false, false),
                                param("city", "text", false, false),
                                param("state", "text", false, false),
                                param("zipCode", "text", false, false)));

                return new EntityGroup("addresses", "Addresses", eps);
        }

        // ─────────────────────────────────────────────
        // CUSTOMERS (backend: /customers)
        // ─────────────────────────────────────────────
        private EntityGroup buildCustomers() {
                List<EndpointInfo> eps = new ArrayList<>();

                eps.add(ep("get-all", "Get All Customers", "GET", "/api/customers"));

                eps.add(ep("get-by-id", "Get Customer by ID", "GET", "/api/customers/{id}",
                                param("id", "number", true, true)));

                // FIXED: was /api/customers/firstName — backend expects /search/firstName
                eps.add(ep("search-fname", "Search by First Name", "GET", "/api/customers/search/firstName",
                                param("firstName", "text", true, false)));

                eps.add(ep("search-lname", "Search by Last Name", "GET", "/api/customers/search/lastName",
                                param("lastName", "text", true, false)));

                eps.add(ep("search-email", "Search by Email", "GET", "/api/customers/search/email",
                                param("email", "text", true, false)));

                eps.add(ep("search-phone", "Search by Phone", "GET", "/api/customers/search/phone",
                                param("phoneNumber", "text", true, false)));

                eps.add(ep("create", "Add Customer", "POST", "/api/customers",
                                param("firstName", "text", true, false),
                                param("lastName", "text", true, false),
                                param("email", "text", true, false),
                                param("phoneNumber", "text", false, false)));

                eps.add(ep("update", "Update Customer", "PUT", "/api/customers/{id}",
                                param("id", "number", true, true),
                                param("firstName", "text", false, false),
                                param("lastName", "text", false, false),
                                param("email", "text", false, false),
                                param("phoneNumber", "text", false, false)));

                eps.add(ep("patch", "Partial Update Customer", "PATCH", "/api/customers/{id}",
                                param("id", "number", true, true),
                                param("firstName", "text", false, false),
                                param("lastName", "text", false, false),
                                param("email", "text", false, false),
                                param("phoneNumber", "text", false, false)));

                return new EntityGroup("customers", "Customers", eps);
        }

        // ─────────────────────────────────────────────
        // TRANSACTIONS (backend: /transactions)
        // ─────────────────────────────────────────────
        private EntityGroup buildTransactions() {
                List<EndpointInfo> eps = new ArrayList<>();

                eps.add(ep("get-all", "Get All Transactions", "GET", "/api/transactions"));

                eps.add(ep("get-by-id", "Get Transaction by ID", "GET", "/api/transactions/{id}",
                                param("id", "number", true, true)));

                eps.add(ep("get-by-customer", "Get Transactions by Customer ID", "GET",
                                "/api/transactions/customer/{customerId}",
                                param("customerId", "number", true, true)));

                eps.add(ep("search-status", "Search by Status", "GET", "/api/transactions/search/status",
                                param("status", "text", true, false)));

                eps.add(ep("search-by-product", "Customers by Product Name", "GET",
                                "/api/transactions/search/by-product",
                                param("name", "text", true, false)));

                eps.add(ep("search-by-customer", "Products by Customer Name", "GET",
                                "/api/transactions/search/by-customer",
                                param("name", "text", true, false)));

                eps.add(ep("create", "Add Transaction", "POST", "/api/transactions",
                                param("customerId", "number", true, false),
                                param("petId", "number", true, false), // ✅ renamed + required
                                param("transactionDate", "text", true, false), // ✅ added (format: yyyy-MM-dd)
                                param("amount", "number", true, false),
                                param("transactionStatus", "text", true, false))); // ✅ renamed

                eps.add(ep("update", "Update Transaction", "PUT", "/api/transactions/{id}",
                                param("id", "number", true, true),
                                param("customerId", "number", false, false),
                                param("petId", "number", false, false), // ✅ renamed
                                param("transactionDate", "text", false, false), // ✅ added
                                param("amount", "number", false, false),
                                param("transactionStatus", "text", false, false))); // ✅ renamed

                eps.add(ep("patch", "Partial Update Transaction", "PATCH", "/api/transactions/{id}",
                                param("id", "number", true, true),
                                param("status", "text", false, false),
                                param("amount", "number", false, false)));

                return new EntityGroup("transactions", "Transactions", eps);
        }

        // ─────────────────────────────────────────────
        // VACCINATIONS (backend: /vaccinations)
        // ─────────────────────────────────────────────
        private EntityGroup buildVaccinations() {
                List<EndpointInfo> eps = new ArrayList<>();

                eps.add(ep("get-all", "Get All Vaccinations", "GET", "/api/vaccinations"));

                eps.add(ep("get-by-id", "Get Vaccination by ID", "GET", "/api/vaccinations/{id}",
                                param("id", "number", true, true)));

                eps.add(ep("search-name", "Search by Name", "GET", "/api/vaccinations/search/name",
                                param("name", "text", true, false)));

                eps.add(ep("search-availability", "Search by Availability", "GET",
                                "/api/vaccinations/search/availability",
                                param("available", "boolean", true, false)));

                eps.add(ep("create", "Add Vaccination", "POST", "/api/vaccinations",
                                param("name", "text", true, false),
                                param("description", "text", false, false),
                                param("price", "number", false, false),
                                param("available", "text", false, false)));

                eps.add(ep("update", "Update Vaccination", "PUT", "/api/vaccinations/{id}",
                                param("id", "number", true, true),
                                param("name", "text", false, false),
                                param("description", "text", false, false),
                                param("price", "number", false, false),
                                param("available", "text", false, false)));

                eps.add(ep("patch", "Partial Update Vaccination", "PATCH", "/api/vaccinations/{id}",
                                param("id", "number", true, true),
                                param("name", "text", false, false),
                                param("available", "text", false, false)));

                return new EntityGroup("vaccinations", "Vaccinations", eps);
        }

        // ─────────────────────────────────────────────
        // PET FOODS (backend: /pet-food)
        // FIXED: was "petfoods" → now correctly mapped to /pet-food
        // ─────────────────────────────────────────────
        private EntityGroup buildPetFoods() {
                List<EndpointInfo> eps = new ArrayList<>();

                eps.add(ep("get-all", "Get All Pet Foods", "GET", "/api/pet-food"));

                eps.add(ep("get-by-id", "Get Pet Food by ID", "GET", "/api/pet-food/{id}",
                                param("id", "number", true, true)));

                eps.add(ep("search-name", "Search by Name", "GET", "/api/pet-food/search/name",
                                param("name", "text", true, false)));

                eps.add(ep("search-brand", "Search by Brand", "GET", "/api/pet-food/search/brand",
                                param("brand", "text", true, false)));

                eps.add(ep("search-type", "Search by Type", "GET", "/api/pet-food/search/type",
                                param("type", "text", true, false)));

                eps.add(ep("search-quantity", "Search by Quantity", "GET", "/api/pet-food/search/quantity",
                                param("quantity", "number", true, false)));

                eps.add(ep("create", "Add Pet Food", "POST", "/api/pet-food",
                                param("name", "text", true, false),
                                param("brand", "text", false, false),
                                param("type", "text", false, false),
                                param("price", "number", false, false),
                                param("quantity", "number", false, false)));

                eps.add(ep("update", "Update Pet Food", "PUT", "/api/pet-food/{id}",
                                param("id", "number", true, true),
                                param("name", "text", false, false),
                                param("brand", "text", false, false),
                                param("type", "text", false, false),
                                param("price", "number", false, false),
                                param("quantity", "number", false, false)));

                eps.add(ep("patch", "Partial Update Pet Food", "PATCH", "/api/pet-food/{id}",
                                param("id", "number", true, true),
                                param("name", "text", false, false),
                                param("brand", "text", false, false),
                                param("type", "text", false, false),
                                param("price", "number", false, false),
                                param("quantity", "number", false, false)));

                return new EntityGroup("petfoods", "Pet Food", eps);
        }

        // ─────────────────────────────────────────────
        // GROOMING SERVICES (backend: /grooming-services)
        // FIXED: was "groomingservices" → now correctly mapped to /grooming-services
        // ─────────────────────────────────────────────
        private EntityGroup buildGroomingServices() {
                List<EndpointInfo> eps = new ArrayList<>();

                eps.add(ep("get-all", "Get All Grooming Services", "GET", "/api/grooming-services"));

                eps.add(ep("get-by-id", "Get Service by ID", "GET", "/api/grooming-services/{id}",
                                param("id", "number", true, true)));

                eps.add(ep("search-name", "Search by Name", "GET", "/api/grooming-services/search/name",
                                param("name", "text", true, false)));

                eps.add(ep("search-price", "Search by Price", "GET", "/api/grooming-services/search/price",
                                param("price", "number", true, false)));

                eps.add(ep("search-availability", "Search by Availability", "GET",
                                "/api/grooming-services/search/availability",
                                param("available", "text", true, false)));

                eps.add(ep("create", "Add Grooming Service", "POST", "/api/grooming-services",
                                param("name", "text", true, false),
                                param("description", "text", false, false),
                                param("price", "number", false, false),
                                param("available", "text", false, false)));

                eps.add(ep("update", "Update Grooming Service", "PUT", "/api/grooming-services/{id}",
                                param("id", "number", true, true),
                                param("name", "text", false, false),
                                param("description", "text", false, false),
                                param("price", "number", false, false),
                                param("available", "text", false, false)));

                eps.add(ep("patch", "Partial Update Service", "PATCH", "/api/grooming-services/{id}",
                                param("id", "number", true, true),
                                param("name", "text", false, false),
                                param("price", "number", false, false),
                                param("available", "text", false, false)));

                return new EntityGroup("groomingservices", "Grooming Services", eps);
        }

        // ─────────────────────────────────────────────
        // SUPPLIERS (backend: /suppliers)
        // ─────────────────────────────────────────────
        private EntityGroup buildSuppliers() {
                List<EndpointInfo> eps = new ArrayList<>();

                eps.add(ep("get-all", "Get All Suppliers", "GET", "/api/suppliers"));

                eps.add(ep("get-by-id", "Get Supplier by ID", "GET", "/api/suppliers/{id}",
                                param("id", "number", true, true)));

                eps.add(ep("search-name", "Search by Name", "GET", "/api/suppliers/search/name",
                                param("name", "text", true, false)));

                eps.add(ep("search-contact", "Search by Contact Person", "GET", "/api/suppliers/search/contactPerson",
                                param("contactPerson", "text", true, false)));

                eps.add(ep("search-phone", "Search by Phone", "GET", "/api/suppliers/search/phone",
                                param("phoneNumber", "text", true, false)));

                eps.add(ep("search-email", "Search by Email", "GET", "/api/suppliers/search/email",
                                param("email", "text", true, false)));

                eps.add(ep("create", "Add Supplier", "POST", "/api/suppliers",
                                param("name", "text", true, false),
                                param("contactPerson", "text", false, false),
                                param("phoneNumber", "text", false, false),
                                param("email", "text", false, false),
                                param("address", "text", false, false)));

                eps.add(ep("update", "Update Supplier", "PUT", "/api/suppliers/{id}",
                                param("id", "number", true, true),
                                param("name", "text", false, false),
                                param("contactPerson", "text", false, false),
                                param("phoneNumber", "text", false, false),
                                param("email", "text", false, false),
                                param("address", "text", false, false)));

                eps.add(ep("patch", "Partial Update Supplier", "PATCH", "/api/suppliers/{id}",
                                param("id", "number", true, true),
                                param("name", "text", false, false),
                                param("contactPerson", "text", false, false),
                                param("phoneNumber", "text", false, false),
                                param("email", "text", false, false)));

                return new EntityGroup("suppliers", "Suppliers", eps);
        }

        // ─────────────────────────────────────────────
        // GENERIC FALLBACK
        // ─────────────────────────────────────────────
        private EntityGroup buildGeneric(String entityId) {
                String name = entityId.substring(0, 1).toUpperCase() + entityId.substring(1);
                List<EndpointInfo> eps = new ArrayList<>();
                eps.add(ep("get-all", "Get All " + name, "GET", "/api/" + entityId));
                eps.add(ep("get-by-id", "Get " + name + " by ID", "GET", "/api/" + entityId + "/{id}",
                                param("id", "number", true, true)));
                eps.add(ep("create", "Create " + name, "POST", "/api/" + entityId,
                                param("name", "text", false, false),
                                param("description", "text", false, false)));
                eps.add(ep("update", "Update " + name, "PUT", "/api/" + entityId + "/{id}",
                                param("id", "number", true, true),
                                param("name", "text", false, false),
                                param("description", "text", false, false)));
                return new EntityGroup(entityId, name, eps);
        }

        // ─────────────────────────────────────────────
        // BUILDER HELPERS
        // ─────────────────────────────────────────────
        private EndpointInfo ep(String id, String name, String method, String url, EndpointParam... params) {
                return new EndpointInfo(id, name, method, url, Arrays.asList(params));
        }

        private EndpointParam param(String name, String type, boolean required, boolean isPathVar) {
                return new EndpointParam(name, type, required, isPathVar);
        }
}