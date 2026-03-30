package com.capgemini_sprint_petshop_group11.frontend.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.capgemini_sprint_petshop_group11.frontend.service.ApiService;

@Controller
public class HomeController {

    @Autowired
    private ApiService apiService;

    @GetMapping("/")
    public String home() {
        return "index";
    }

    // Helper: set pagination model attributes
    @SuppressWarnings("unchecked")
    private void setPaginatedData(Model model, String entity, String paginationUrl,
            String defaultSortField,
            int page, int size, String sortField, String sortDir,
            String filterField, String filterOp, String filterValue) {
        if (sortField == null || sortField.isBlank()) sortField = defaultSortField;
        if (sortDir == null || sortDir.isBlank()) sortDir = "asc";
        if (filterOp == null || filterOp.isBlank()) filterOp = "eq";

        Map<?, ?> pageData = apiService.getPaginated(entity, page, size, sortField, sortDir, filterField, filterOp, filterValue);
        model.addAttribute("pageData", pageData);
        model.addAttribute("pageContent", pageData != null ? pageData.get("content") : null);
        model.addAttribute("totalPages", pageData != null ? pageData.get("totalPages") : 0);
        model.addAttribute("totalElements", pageData != null ? pageData.get("totalElements") : 0);
        model.addAttribute("currentPage", page);
        model.addAttribute("currentSize", size);
        model.addAttribute("currentSortField", sortField);
        model.addAttribute("currentSortDir", sortDir);
        model.addAttribute("currentFilterField", filterField != null ? filterField : "");
        model.addAttribute("currentFilterOp", filterOp);
        model.addAttribute("currentFilterValue", filterValue != null ? filterValue : "");
        model.addAttribute("paginationUrl", paginationUrl);
    }

    // Helper: strip blank/empty values from form payload to avoid overwriting existing data with nulls
    private void stripBlankValues(Map<String, Object> payload) {
        payload.entrySet().removeIf(e -> e.getValue() == null || e.getValue().toString().isBlank());
    }

    // ==================== Member 1 ====================
    @GetMapping("/member1")
    public String member1(Model model) {
        return "member1";
    }

    @GetMapping("/member1/pets")
    public String getPets(Model model,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String sortField,
            @RequestParam(defaultValue = "asc") String sortDir,
            @RequestParam(required = false) String filterField,
            @RequestParam(required = false) String filterOp,
            @RequestParam(required = false) String filterValue) {
        try {
            model.addAttribute("dataTitle", "All Pets");
            setPaginatedData(model, "pets", "/member1/pets", "petId",
                    page, size, sortField, sortDir, filterField, filterOp, filterValue);
        } catch (Exception e) {
            model.addAttribute("dataTitle", "Error");
            model.addAttribute("errorMessage", "Failed to fetch pets: " + e.getMessage());
        }
        model.addAttribute("backUrl", "/member1");
        model.addAttribute("memberName", "Member 1");
        return "results";
    }

    @GetMapping("/member1/pets/{id}")
    public String getPet(@PathVariable("id") Long id, Model model) {
        try {
            model.addAttribute("dataTitle", "Pet Details");
            model.addAttribute("singleData", apiService.getPet(id));
        } catch (Exception e) {
            model.addAttribute("dataTitle", "Error");
            model.addAttribute("errorMessage", "Pet not found with ID: " + id);
        }
        model.addAttribute("backUrl", "/member1");
        model.addAttribute("memberName", "Member 1");
        return "results";
    }

    @GetMapping("/member1/pets/category/{name}")
    public String getPetsByCategory(@PathVariable("name") String name, Model model) {
        try {
            model.addAttribute("dataTitle", "Pets in Category: " + name);
            model.addAttribute("dataList", apiService.getPetsByCategory(name));
        } catch (Exception e) {
            model.addAttribute("dataTitle", "Error");
            model.addAttribute("errorMessage", "Failed to fetch pets for category: " + name);
        }
        model.addAttribute("backUrl", "/member1");
        model.addAttribute("memberName", "Member 1");
        return "results";
    }

    @GetMapping("/member1/pets/search/breed/{breed}")
    public String searchPetsByBreed(@PathVariable("breed") String breed, Model model) {
        try {
            model.addAttribute("dataTitle", "Pets by Breed: " + breed);
            model.addAttribute("dataList", apiService.getPetsByBreed(breed));
        } catch (Exception e) {
            model.addAttribute("dataTitle", "Error");
            model.addAttribute("errorMessage", "Failed to search pets by breed: " + breed);
        }
        model.addAttribute("backUrl", "/member1");
        model.addAttribute("memberName", "Member 1");
        return "results";
    }

    @GetMapping("/member1/pets/search/age/{age}")
    public String searchPetsByAge(@PathVariable("age") Integer age, Model model) {
        try {
            model.addAttribute("dataTitle", "Pets by Age: " + age);
            model.addAttribute("dataList", apiService.getPetsByAge(age));
        } catch (Exception e) {
            model.addAttribute("dataTitle", "Error");
            model.addAttribute("errorMessage", "Failed to search pets by age: " + age);
        }
        model.addAttribute("backUrl", "/member1");
        model.addAttribute("memberName", "Member 1");
        return "results";
    }

    @PostMapping("/member1/pets/add")
    public String addPet(@RequestParam Map<String, Object> payload, RedirectAttributes ra) {
        try {
            stripBlankValues(payload);
            apiService.addPet(payload);
            ra.addFlashAttribute("successMsg", "Pet added successfully");
        } catch (Exception e) {
            ra.addFlashAttribute("errorMsg", "Failed to add pet: " + e.getMessage());
        }
        return "redirect:/member1";
    }

    @PostMapping("/member1/pets/update")
    public String updatePet(@RequestParam Map<String, Object> payload, RedirectAttributes ra) {
        try {
            Long id = Long.parseLong(payload.remove("id").toString());
            stripBlankValues(payload);
            apiService.updatePet(id, payload);
            ra.addFlashAttribute("successMsg", "Pet updated successfully");
        } catch (Exception e) {
            ra.addFlashAttribute("errorMsg", "Failed to update pet: " + e.getMessage());
        }
        return "redirect:/member1";
    }

    @GetMapping("/member1/categories")
    public String getAllCategories(Model model) {
        try {
            model.addAttribute("dataTitle", "All Categories");
            model.addAttribute("dataList", apiService.getAllCategories());
        } catch (Exception e) {
            model.addAttribute("dataTitle", "Error");
            model.addAttribute("errorMessage", "Failed to fetch categories: " + e.getMessage());
        }
        model.addAttribute("backUrl", "/member1");
        model.addAttribute("memberName", "Member 1");
        return "results";
    }

    @GetMapping("/member1/categories/{id}")
    public String getCategoryById(@PathVariable("id") Long id, Model model) {
        try {
            model.addAttribute("dataTitle", "Category Details");
            model.addAttribute("singleData", apiService.getCategoryById(id));
        } catch (Exception e) {
            model.addAttribute("dataTitle", "Error");
            model.addAttribute("errorMessage", "Category not found with ID: " + id);
        }
        model.addAttribute("backUrl", "/member1");
        model.addAttribute("memberName", "Member 1");
        return "results";
    }

    @PostMapping("/member1/categories/add")
    public String addCategory(@RequestParam Map<String, Object> payload, RedirectAttributes ra) {
        try {
            stripBlankValues(payload);
            apiService.addCategory(payload);
            ra.addFlashAttribute("successMsg", "Category added successfully");
        } catch (Exception e) {
            ra.addFlashAttribute("errorMsg", "Failed to add category: " + e.getMessage());
        }
        return "redirect:/member1";
    }

    @PostMapping("/member1/categories/update")
    public String updateCategory(@RequestParam Map<String, Object> payload, RedirectAttributes ra) {
        try {
            Long id = Long.parseLong(payload.remove("id").toString());
            stripBlankValues(payload);
            apiService.updateCategory(id, payload);
            ra.addFlashAttribute("successMsg", "Category updated successfully");
        } catch (Exception e) {
            ra.addFlashAttribute("errorMsg", "Failed to update category: " + e.getMessage());
        }
        return "redirect:/member1";
    }


    @GetMapping("/member2")
    public String member2(Model model) {
        return "member2";
    }

    @GetMapping("/member2/employees")
    public String getAllEmployees(Model model,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String sortField,
            @RequestParam(defaultValue = "asc") String sortDir,
            @RequestParam(required = false) String filterField,
            @RequestParam(required = false) String filterOp,
            @RequestParam(required = false) String filterValue) {
        try {
            model.addAttribute("dataTitle", "All Employees");
            setPaginatedData(model, "employees", "/member2/employees", "employeeId",
                    page, size, sortField, sortDir, filterField, filterOp, filterValue);
        } catch (Exception e) {
            model.addAttribute("dataTitle", "Error");
            model.addAttribute("errorMessage", "Failed to fetch employees: " + e.getMessage());
        }
        model.addAttribute("backUrl", "/member2");
        model.addAttribute("memberName", "Member 2");
        return "results";
    }

    @GetMapping("/member2/addresses")
    public String getAllAddresses(Model model,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String sortField,
            @RequestParam(defaultValue = "asc") String sortDir,
            @RequestParam(required = false) String filterField,
            @RequestParam(required = false) String filterOp,
            @RequestParam(required = false) String filterValue) {
        try {
            model.addAttribute("dataTitle", "All Addresses");
            setPaginatedData(model, "addresses", "/member2/addresses", "addressId",
                    page, size, sortField, sortDir, filterField, filterOp, filterValue);
        } catch (Exception e) {
            model.addAttribute("dataTitle", "Error");
            model.addAttribute("errorMessage", "Failed to fetch addresses: " + e.getMessage());
        }
        model.addAttribute("backUrl", "/member2");
        model.addAttribute("memberName", "Member 2");
        return "results";
    }

    @GetMapping("/member2/employees/search/firstName/{name}")
    public String searchEmployeeByFirstName(@PathVariable("name") String name, Model model) {
        try {
            model.addAttribute("dataTitle", "Employees by First Name: " + name);
            model.addAttribute("dataList", apiService.getEmployeesByFirstName(name));
        } catch (Exception e) {
            model.addAttribute("dataTitle", "Error");
            model.addAttribute("errorMessage", "Failed to search employees: " + e.getMessage());
        }
        model.addAttribute("backUrl", "/member2");
        model.addAttribute("memberName", "Member 2");
        return "results";
    }

    @GetMapping("/member2/employees/search/lastName/{name}")
    public String searchEmployeeByLastName(@PathVariable("name") String name, Model model) {
        try {
            model.addAttribute("dataTitle", "Employees by Last Name: " + name);
            model.addAttribute("dataList", apiService.getEmployeesByLastName(name));
        } catch (Exception e) {
            model.addAttribute("dataTitle", "Error");
            model.addAttribute("errorMessage", "Failed to search employees: " + e.getMessage());
        }
        model.addAttribute("backUrl", "/member2");
        model.addAttribute("memberName", "Member 2");
        return "results";
    }

    @GetMapping("/member2/employees/search/email/{email}")
    public String searchEmployeeByEmail(@PathVariable("email") String email, Model model) {
        try {
            model.addAttribute("dataTitle", "Employees by Email: " + email);
            model.addAttribute("dataList", apiService.getEmployeesByEmail(email));
        } catch (Exception e) {
            model.addAttribute("dataTitle", "Error");
            model.addAttribute("errorMessage", "Failed to search employees: " + e.getMessage());
        }
        model.addAttribute("backUrl", "/member2");
        model.addAttribute("memberName", "Member 2");
        return "results";
    }

    @GetMapping("/member2/employees/search/phone/{phone}")
    public String searchEmployeeByPhone(@PathVariable("phone") String phone, Model model) {
        try {
            model.addAttribute("dataTitle", "Employees by Phone: " + phone);
            model.addAttribute("dataList", apiService.getEmployeesByPhone(phone));
        } catch (Exception e) {
            model.addAttribute("dataTitle", "Error");
            model.addAttribute("errorMessage", "Failed to search employees: " + e.getMessage());
        }
        model.addAttribute("backUrl", "/member2");
        model.addAttribute("memberName", "Member 2");
        return "results";
    }

    @GetMapping("/member2/addresses/search/street/{street}")
    public String searchAddressByStreet(@PathVariable("street") String street, Model model) {
        try {
            model.addAttribute("dataTitle", "Addresses by Street: " + street);
            model.addAttribute("dataList", apiService.getAddressesByStreet(street));
        } catch (Exception e) {
            model.addAttribute("dataTitle", "Error");
            model.addAttribute("errorMessage", "Failed to search addresses: " + e.getMessage());
        }
        model.addAttribute("backUrl", "/member2");
        model.addAttribute("memberName", "Member 2");
        return "results";
    }

    @GetMapping("/member2/addresses/search/city/{city}")
    public String searchAddressByCity(@PathVariable("city") String city, Model model) {
        try {
            model.addAttribute("dataTitle", "Addresses by City: " + city);
            model.addAttribute("dataList", apiService.getAddressesByCity(city));
        } catch (Exception e) {
            model.addAttribute("dataTitle", "Error");
            model.addAttribute("errorMessage", "Failed to search addresses: " + e.getMessage());
        }
        model.addAttribute("backUrl", "/member2");
        model.addAttribute("memberName", "Member 2");
        return "results";
    }

    @GetMapping("/member2/addresses/search/state/{state}")
    public String searchAddressByState(@PathVariable("state") String state, Model model) {
        try {
            model.addAttribute("dataTitle", "Addresses by State: " + state);
            model.addAttribute("dataList", apiService.getAddressesByState(state));
        } catch (Exception e) {
            model.addAttribute("dataTitle", "Error");
            model.addAttribute("errorMessage", "Failed to search addresses: " + e.getMessage());
        }
        model.addAttribute("backUrl", "/member2");
        model.addAttribute("memberName", "Member 2");
        return "results";
    }

    @GetMapping("/member2/addresses/search/zipcode/{zipcode}")
    public String searchAddressByZipcode(@PathVariable("zipcode") String zipcode, Model model) {
        try {
            model.addAttribute("dataTitle", "Addresses by Zipcode: " + zipcode);
            model.addAttribute("dataList", apiService.getAddressesByZipcode(zipcode));
        } catch (Exception e) {
            model.addAttribute("dataTitle", "Error");
            model.addAttribute("errorMessage", "Failed to search addresses: " + e.getMessage());
        }
        model.addAttribute("backUrl", "/member2");
        model.addAttribute("memberName", "Member 2");
        return "results";
    }

    @PostMapping("/member2/employees/add")
    public String addEmployee(@RequestParam Map<String, Object> payload, RedirectAttributes ra) {
        try { stripBlankValues(payload); apiService.addEmployee(payload); ra.addFlashAttribute("successMsg", "Employee added successfully"); }
        catch (Exception e) { ra.addFlashAttribute("errorMsg", "Failed: " + e.getMessage()); }
        return "redirect:/member2";
    }

    @PostMapping("/member2/employees/update")
    public String updateEmployee(@RequestParam Map<String, Object> payload, RedirectAttributes ra) {
        try { Long id = Long.parseLong(payload.remove("id").toString()); stripBlankValues(payload); apiService.updateEmployee(id, payload); ra.addFlashAttribute("successMsg", "Employee updated"); }
        catch (Exception e) { ra.addFlashAttribute("errorMsg", "Failed: " + e.getMessage()); }
        return "redirect:/member2";
    }

    @PostMapping("/member2/addresses/add")
    public String addAddress(@RequestParam Map<String, Object> payload, RedirectAttributes ra) {
        try { stripBlankValues(payload); apiService.addAddress(payload); ra.addFlashAttribute("successMsg", "Address added"); }
        catch (Exception e) { ra.addFlashAttribute("errorMsg", "Failed: " + e.getMessage()); }
        return "redirect:/member2";
    }

    @PostMapping("/member2/addresses/update")
    public String updateAddress(@RequestParam Map<String, Object> payload, RedirectAttributes ra) {
        try { Long id = Long.parseLong(payload.remove("id").toString()); stripBlankValues(payload); apiService.updateAddress(id, payload); ra.addFlashAttribute("successMsg", "Address updated"); }
        catch (Exception e) { ra.addFlashAttribute("errorMsg", "Failed: " + e.getMessage()); }
        return "redirect:/member2";
    }

    // ==================== Member 3 ====================
    @GetMapping("/member3")
    public String member3(Model model) {
        return "member3";
    }

    @GetMapping("/member3/customers")
    public String getCustomers(Model model,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String sortField,
            @RequestParam(defaultValue = "asc") String sortDir,
            @RequestParam(required = false) String filterField,
            @RequestParam(required = false) String filterOp,
            @RequestParam(required = false) String filterValue) {
        try {
            model.addAttribute("dataTitle", "All Customers");
            setPaginatedData(model, "customers", "/member3/customers", "customerId",
                    page, size, sortField, sortDir, filterField, filterOp, filterValue);
        } catch (Exception e) {
            model.addAttribute("dataTitle", "Error");
            model.addAttribute("errorMessage", "Failed to fetch customers: " + e.getMessage());
        }
        model.addAttribute("backUrl", "/member3");
        model.addAttribute("memberName", "Member 3");
        return "results";
    }

    @GetMapping("/member3/customers/{id}")
    public String getCustomer(@PathVariable("id") Long id, Model model) {
        try {
            model.addAttribute("dataTitle", "Customer Details");
            model.addAttribute("singleData", apiService.getCustomer(id));
        } catch (Exception e) {
            model.addAttribute("dataTitle", "Error");
            model.addAttribute("errorMessage", "Customer not found with ID: " + id);
        }
        model.addAttribute("backUrl", "/member3");
        model.addAttribute("memberName", "Member 3");
        return "results";
    }

    @GetMapping("/member3/customers/{id}/transactions")
    public String getTransactions(@PathVariable("id") Long id, Model model) {
        try {
            model.addAttribute("dataTitle", "Transactions for Customer " + id);
            model.addAttribute("dataList", apiService.getCustomerTransactions(id));
        } catch (Exception e) {
            model.addAttribute("dataTitle", "Error");
            model.addAttribute("errorMessage", "No transactions found for Customer ID: " + id + ". The customer may not exist.");
        }
        model.addAttribute("backUrl", "/member3");
        model.addAttribute("memberName", "Member 3");
        return "results";
    }

    @GetMapping("/member3/transactions")
    public String getAllTransactions(Model model,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String sortField,
            @RequestParam(defaultValue = "asc") String sortDir,
            @RequestParam(required = false) String filterField,
            @RequestParam(required = false) String filterOp,
            @RequestParam(required = false) String filterValue) {
        try {
            model.addAttribute("dataTitle", "All Transactions");
            setPaginatedData(model, "transactions", "/member3/transactions", "transactionId",
                    page, size, sortField, sortDir, filterField, filterOp, filterValue);
        } catch (Exception e) {
            model.addAttribute("dataTitle", "Error");
            model.addAttribute("errorMessage", "Failed to fetch transactions: " + e.getMessage());
        }
        model.addAttribute("backUrl", "/member3");
        model.addAttribute("memberName", "Member 3");
        return "results";
    }

    @GetMapping("/member3/transactions/search/status/{status}")
    public String searchTransactionByStatus(@PathVariable("status") String status, Model model) {
        try { model.addAttribute("dataTitle", "Transactions by Status: " + status); model.addAttribute("dataList", apiService.getTransactionsByStatus(status)); }
        catch (Exception e) { model.addAttribute("dataTitle", "Error"); model.addAttribute("errorMessage", "Failed: " + e.getMessage()); }
        model.addAttribute("backUrl", "/member3"); model.addAttribute("memberName", "Member 3");
        return "results";
    }

    @GetMapping("/member3/transactions/search/pet/{petId}")
    public String searchTransactionByPet(@PathVariable("petId") Long petId, Model model) {
        try { model.addAttribute("dataTitle", "Transactions by Pet ID: " + petId); model.addAttribute("dataList", apiService.getTransactionsByPet(petId)); }
        catch (Exception e) { model.addAttribute("dataTitle", "Error"); model.addAttribute("errorMessage", "Failed: " + e.getMessage()); }
        model.addAttribute("backUrl", "/member3"); model.addAttribute("memberName", "Member 3");
        return "results";
    }

    @GetMapping("/member3/transactions/search/date/{date}")
    public String searchTransactionByDate(@PathVariable("date") String date, Model model) {
        try { model.addAttribute("dataTitle", "Transactions by Date: " + date); model.addAttribute("dataList", apiService.getTransactionsByDate(date)); }
        catch (Exception e) { model.addAttribute("dataTitle", "Error"); model.addAttribute("errorMessage", "Failed: " + e.getMessage()); }
        model.addAttribute("backUrl", "/member3"); model.addAttribute("memberName", "Member 3");
        return "results";
    }

    @GetMapping("/member3/customers/search/firstName/{name}")
    public String searchCustomerByFirstName(@PathVariable("name") String name, Model model) {
        try { model.addAttribute("dataTitle", "Customers by First Name: " + name); model.addAttribute("dataList", apiService.getCustomersByFirstName(name)); }
        catch (Exception e) { model.addAttribute("dataTitle", "Error"); model.addAttribute("errorMessage", "Failed: " + e.getMessage()); }
        model.addAttribute("backUrl", "/member3"); model.addAttribute("memberName", "Member 3");
        return "results";
    }

    @GetMapping("/member3/customers/search/lastName/{name}")
    public String searchCustomerByLastName(@PathVariable("name") String name, Model model) {
        try { model.addAttribute("dataTitle", "Customers by Last Name: " + name); model.addAttribute("dataList", apiService.getCustomersByLastName(name)); }
        catch (Exception e) { model.addAttribute("dataTitle", "Error"); model.addAttribute("errorMessage", "Failed: " + e.getMessage()); }
        model.addAttribute("backUrl", "/member3"); model.addAttribute("memberName", "Member 3");
        return "results";
    }

    @GetMapping("/member3/customers/search/email/{email}")
    public String searchCustomerByEmail(@PathVariable("email") String email, Model model) {
        try { model.addAttribute("dataTitle", "Customers by Email: " + email); model.addAttribute("dataList", apiService.getCustomersByEmail(email)); }
        catch (Exception e) { model.addAttribute("dataTitle", "Error"); model.addAttribute("errorMessage", "Failed: " + e.getMessage()); }
        model.addAttribute("backUrl", "/member3"); model.addAttribute("memberName", "Member 3");
        return "results";
    }

    @GetMapping("/member3/customers/search/phone/{phone}")
    public String searchCustomerByPhone(@PathVariable("phone") String phone, Model model) {
        try { model.addAttribute("dataTitle", "Customers by Phone: " + phone); model.addAttribute("dataList", apiService.getCustomersByPhone(phone)); }
        catch (Exception e) { model.addAttribute("dataTitle", "Error"); model.addAttribute("errorMessage", "Failed: " + e.getMessage()); }
        model.addAttribute("backUrl", "/member3"); model.addAttribute("memberName", "Member 3");
        return "results";
    }

    @PostMapping("/member3/customers/add")
    public String addCustomer(@RequestParam Map<String, Object> payload, RedirectAttributes ra) {
        try { stripBlankValues(payload); apiService.addCustomer(payload); ra.addFlashAttribute("successMsg", "Customer added"); }
        catch (Exception e) { ra.addFlashAttribute("errorMsg", "Failed: " + e.getMessage()); }
        return "redirect:/member3";
    }

    @PostMapping("/member3/customers/update")
    public String updateCustomer(@RequestParam Map<String, Object> payload, RedirectAttributes ra) {
        try { Long id = Long.parseLong(payload.remove("id").toString()); stripBlankValues(payload); apiService.updateCustomer(id, payload); ra.addFlashAttribute("successMsg", "Customer updated"); }
        catch (Exception e) { ra.addFlashAttribute("errorMsg", "Failed: " + e.getMessage()); }
        return "redirect:/member3";
    }

    @PostMapping("/member3/transactions/add")
    public String addTransaction(@RequestParam Map<String, Object> payload, RedirectAttributes ra) {
        try { stripBlankValues(payload); apiService.addTransaction(payload); ra.addFlashAttribute("successMsg", "Transaction added"); }
        catch (Exception e) { ra.addFlashAttribute("errorMsg", "Failed: " + e.getMessage()); }
        return "redirect:/member3";
    }

    @PostMapping("/member3/transactions/update")
    public String updateTransaction(@RequestParam Map<String, Object> payload, RedirectAttributes ra) {
        try { Long id = Long.parseLong(payload.remove("id").toString()); stripBlankValues(payload); apiService.updateTransaction(id, payload); ra.addFlashAttribute("successMsg", "Transaction updated"); }
        catch (Exception e) { ra.addFlashAttribute("errorMsg", "Failed: " + e.getMessage()); }
        return "redirect:/member3";
    }

    @GetMapping("/member3/search/customers-by-product/{productName}")
    public String searchCustomersByProduct(@PathVariable("productName") String productName, Model model) {
        try { model.addAttribute("dataTitle", "Customers who purchased: " + productName); model.addAttribute("dataList", apiService.getCustomersByProductName(productName)); }
        catch (Exception e) { model.addAttribute("dataTitle", "Error"); model.addAttribute("errorMessage", "Failed: " + e.getMessage()); }
        model.addAttribute("backUrl", "/member3"); model.addAttribute("memberName", "Member 3");
        return "results";
    }

    @GetMapping("/member3/search/products-by-customer/{customerName}")
    public String searchProductsByCustomer(@PathVariable("customerName") String customerName, Model model) {
        try { model.addAttribute("dataTitle", "Products purchased by: " + customerName); model.addAttribute("dataList", apiService.getProductsByCustomerName(customerName)); }
        catch (Exception e) { model.addAttribute("dataTitle", "Error"); model.addAttribute("errorMessage", "Failed: " + e.getMessage()); }
        model.addAttribute("backUrl", "/member3"); model.addAttribute("memberName", "Member 3");
        return "results";
    }

    // ==================== Member 4 ====================
    @GetMapping("/member4")
    public String member4(Model model) {
        return "member4";
    }

    @GetMapping("/member4/food")
    public String getFood(Model model,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String sortField,
            @RequestParam(defaultValue = "asc") String sortDir,
            @RequestParam(required = false) String filterField,
            @RequestParam(required = false) String filterOp,
            @RequestParam(required = false) String filterValue) {
        try {
            model.addAttribute("dataTitle", "Pet Food Inventory");
            setPaginatedData(model, "pet-food", "/member4/food", "foodId",
                    page, size, sortField, sortDir, filterField, filterOp, filterValue);
        } catch (Exception e) {
            model.addAttribute("dataTitle", "Error");
            model.addAttribute("errorMessage", "Failed to fetch pet food: " + e.getMessage());
        }
        model.addAttribute("backUrl", "/member4");
        model.addAttribute("memberName", "Member 4");
        return "results";
    }

    @GetMapping("/member4/food/{id}")
    public String getFoodById(@PathVariable("id") Long id, Model model) {
        try { model.addAttribute("dataTitle", "Food Details"); model.addAttribute("singleData", apiService.getFood(id)); }
        catch (Exception e) { model.addAttribute("dataTitle", "Error"); model.addAttribute("errorMessage", "Pet food not found with ID: " + id); }
        model.addAttribute("backUrl", "/member4"); model.addAttribute("memberName", "Member 4");
        return "results";
    }

    @PostMapping("/member4/food/add")
    public String addFood(@RequestParam Map<String, Object> payload, RedirectAttributes ra) {
        try { stripBlankValues(payload); apiService.addPetFood(payload); ra.addFlashAttribute("successMsg", "Pet Food added"); }
        catch (Exception e) { ra.addFlashAttribute("errorMsg", "Error: " + e.getMessage()); }
        return "redirect:/member4";
    }

    @PostMapping("/member4/food/update")
    public String updateFood(@RequestParam Map<String, Object> payload, RedirectAttributes ra) {
        try { Long id = Long.parseLong(payload.remove("id").toString()); stripBlankValues(payload); apiService.updatePetFood(id, payload); ra.addFlashAttribute("successMsg", "Pet Food updated"); }
        catch (Exception e) { ra.addFlashAttribute("errorMsg", "Error: " + e.getMessage()); }
        return "redirect:/member4";
    }

    @GetMapping("/member4/pets/{id}/vaccinations")
    public String getVaccinations(@PathVariable("id") Long id, Model model) {
        try { model.addAttribute("dataTitle", "Vaccinations for Pet " + id); model.addAttribute("dataList", apiService.getPetVaccinations(id)); }
        catch (Exception e) { model.addAttribute("dataTitle", "Error"); model.addAttribute("errorMessage", "Failed to fetch vaccinations for pet ID: " + id); }
        model.addAttribute("backUrl", "/member4"); model.addAttribute("memberName", "Member 4");
        return "results";
    }

    @GetMapping("/member4/vaccinations")
    public String getAllVaccinations(Model model,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String sortField,
            @RequestParam(defaultValue = "asc") String sortDir,
            @RequestParam(required = false) String filterField,
            @RequestParam(required = false) String filterOp,
            @RequestParam(required = false) String filterValue) {
        try {
            model.addAttribute("dataTitle", "All Vaccinations");
            setPaginatedData(model, "vaccinations", "/member4/vaccinations", "vaccinationId",
                    page, size, sortField, sortDir, filterField, filterOp, filterValue);
        } catch (Exception e) {
            model.addAttribute("dataTitle", "Error");
            model.addAttribute("errorMessage", "Failed to fetch vaccinations: " + e.getMessage());
        }
        model.addAttribute("backUrl", "/member4");
        model.addAttribute("memberName", "Member 4");
        return "results";
    }

    @PostMapping("/member4/vaccinations/add")
    public String addVaccination(@RequestParam Map<String, Object> payload, RedirectAttributes ra) {
        try { stripBlankValues(payload); apiService.addVaccination(payload); ra.addFlashAttribute("successMsg", "Vaccination added"); }
        catch (Exception e) { ra.addFlashAttribute("errorMsg", "Error: " + e.getMessage()); }
        return "redirect:/member4";
    }

    @PostMapping("/member4/vaccinations/update")
    public String updateVaccination(@RequestParam Map<String, Object> payload, RedirectAttributes ra) {
        try { Long id = Long.parseLong(payload.remove("id").toString()); stripBlankValues(payload); apiService.updateVaccination(id, payload); ra.addFlashAttribute("successMsg", "Vaccination updated"); }
        catch (Exception e) { ra.addFlashAttribute("errorMsg", "Error: " + e.getMessage()); }
        return "redirect:/member4";
    }

    @GetMapping("/member4/vaccinations/search/name/{name}")
    public String searchVaccinationsByName(@PathVariable("name") String name, Model model) {
        try { model.addAttribute("dataTitle", "Vaccinations by Name: " + name); model.addAttribute("dataList", apiService.getVaccinationsByName(name)); }
        catch (Exception e) { model.addAttribute("dataTitle", "Error"); model.addAttribute("errorMessage", "Failed: " + e.getMessage()); }
        model.addAttribute("backUrl", "/member4"); model.addAttribute("memberName", "Member 4");
        return "results";
    }

    @GetMapping("/member4/vaccinations/search/availability/{availability}")
    public String searchVaccinationsByAvailability(@PathVariable("availability") Boolean availability, Model model) {
        try { model.addAttribute("dataTitle", "Vaccinations by Availability: " + availability); model.addAttribute("dataList", apiService.getVaccinationsByAvailability(availability)); }
        catch (Exception e) { model.addAttribute("dataTitle", "Error"); model.addAttribute("errorMessage", "Failed: " + e.getMessage()); }
        model.addAttribute("backUrl", "/member4"); model.addAttribute("memberName", "Member 4");
        return "results";
    }

    @GetMapping("/member4/petfood/search/name/{name}")
    public String searchPetFoodByName(@PathVariable("name") String name, Model model) {
        try { model.addAttribute("dataTitle", "Pet Food by Name: " + name); model.addAttribute("dataList", apiService.getPetFoodByName(name)); }
        catch (Exception e) { model.addAttribute("dataTitle", "Error"); model.addAttribute("errorMessage", "Failed: " + e.getMessage()); }
        model.addAttribute("backUrl", "/member4"); model.addAttribute("memberName", "Member 4");
        return "results";
    }

    @GetMapping("/member4/petfood/search/brand/{brand}")
    public String searchPetFoodByBrand(@PathVariable("brand") String brand, Model model) {
        try { model.addAttribute("dataTitle", "Pet Food by Brand: " + brand); model.addAttribute("dataList", apiService.getPetFoodByBrand(brand)); }
        catch (Exception e) { model.addAttribute("dataTitle", "Error"); model.addAttribute("errorMessage", "Failed: " + e.getMessage()); }
        model.addAttribute("backUrl", "/member4"); model.addAttribute("memberName", "Member 4");
        return "results";
    }

    @GetMapping("/member4/petfood/search/type/{type}")
    public String searchPetFoodByType(@PathVariable("type") String type, Model model) {
        try { model.addAttribute("dataTitle", "Pet Food by Type: " + type); model.addAttribute("dataList", apiService.getPetFoodByType(type)); }
        catch (Exception e) { model.addAttribute("dataTitle", "Error"); model.addAttribute("errorMessage", "Failed: " + e.getMessage()); }
        model.addAttribute("backUrl", "/member4"); model.addAttribute("memberName", "Member 4");
        return "results";
    }

    @GetMapping("/member4/petfood/search/quantity/{quantity}")
    public String searchPetFoodByQuantity(@PathVariable("quantity") Integer quantity, Model model) {
        try { model.addAttribute("dataTitle", "Pet Food by Quantity: " + quantity); model.addAttribute("dataList", apiService.getPetFoodByQuantity(quantity)); }
        catch (Exception e) { model.addAttribute("dataTitle", "Error"); model.addAttribute("errorMessage", "Failed: " + e.getMessage()); }
        model.addAttribute("backUrl", "/member4"); model.addAttribute("memberName", "Member 4");
        return "results";
    }

    // ==================== Member 5 ====================
    @GetMapping("/member5")
    public String member5(Model model) {
        return "member5";
    }

    @GetMapping("/member5/suppliers")
    public String getSuppliers(Model model,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String sortField,
            @RequestParam(defaultValue = "asc") String sortDir,
            @RequestParam(required = false) String filterField,
            @RequestParam(required = false) String filterOp,
            @RequestParam(required = false) String filterValue) {
        try {
            model.addAttribute("dataTitle", "All Suppliers");
            setPaginatedData(model, "suppliers", "/member5/suppliers", "supplierId",
                    page, size, sortField, sortDir, filterField, filterOp, filterValue);
        } catch (Exception e) {
            model.addAttribute("dataTitle", "Error");
            model.addAttribute("errorMessage", "Failed to fetch suppliers: " + e.getMessage());
        }
        model.addAttribute("backUrl", "/member5");
        model.addAttribute("memberName", "Member 5");
        return "results";
    }

    @GetMapping("/member5/suppliers/{id}")
    public String getSupplierById(@PathVariable("id") Long id, Model model) {
        try { model.addAttribute("dataTitle", "Supplier Details"); model.addAttribute("singleData", apiService.getSupplier(id)); }
        catch (Exception e) { model.addAttribute("dataTitle", "Error"); model.addAttribute("errorMessage", "Supplier not found with ID: " + id); }
        model.addAttribute("backUrl", "/member5"); model.addAttribute("memberName", "Member 5");
        return "results";
    }

    @GetMapping("/member5/grooming")
    public String getAllGrooming(Model model,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String sortField,
            @RequestParam(defaultValue = "asc") String sortDir,
            @RequestParam(required = false) String filterField,
            @RequestParam(required = false) String filterOp,
            @RequestParam(required = false) String filterValue) {
        try {
            model.addAttribute("dataTitle", "All Grooming Services");
            setPaginatedData(model, "grooming-services", "/member5/grooming", "serviceId",
                    page, size, sortField, sortDir, filterField, filterOp, filterValue);
        } catch (Exception e) {
            model.addAttribute("dataTitle", "Error");
            model.addAttribute("errorMessage", "Failed to fetch grooming services: " + e.getMessage());
        }
        model.addAttribute("backUrl", "/member5");
        model.addAttribute("memberName", "Member 5");
        return "results";
    }

    @GetMapping("/member5/grooming/search/name/{name}")
    public String searchGroomingByName(@PathVariable("name") String name, Model model) {
        try { model.addAttribute("dataTitle", "Grooming Services by Name: " + name); model.addAttribute("dataList", apiService.getGroomingServicesByName(name)); }
        catch (Exception e) { model.addAttribute("dataTitle", "Error"); model.addAttribute("errorMessage", "Failed: " + e.getMessage()); }
        model.addAttribute("backUrl", "/member5"); model.addAttribute("memberName", "Member 5");
        return "results";
    }

    @GetMapping("/member5/grooming/search/price/{price}")
    public String searchGroomingByPrice(@PathVariable("price") Double price, Model model) {
        try { model.addAttribute("dataTitle", "Grooming Services by Price: " + price); model.addAttribute("dataList", apiService.getGroomingServicesByPrice(price)); }
        catch (Exception e) { model.addAttribute("dataTitle", "Error"); model.addAttribute("errorMessage", "Failed: " + e.getMessage()); }
        model.addAttribute("backUrl", "/member5"); model.addAttribute("memberName", "Member 5");
        return "results";
    }

    @GetMapping("/member5/grooming/search/availability/{availability}")
    public String searchGroomingByAvailability(@PathVariable("availability") Boolean availability, Model model) {
        try { model.addAttribute("dataTitle", "Grooming Services by Availability: " + availability); model.addAttribute("dataList", apiService.getGroomingServicesByAvailability(availability)); }
        catch (Exception e) { model.addAttribute("dataTitle", "Error"); model.addAttribute("errorMessage", "Failed: " + e.getMessage()); }
        model.addAttribute("backUrl", "/member5"); model.addAttribute("memberName", "Member 5");
        return "results";
    }

    @GetMapping("/member5/suppliers/search/name/{name}")
    public String searchSuppliersByName(@PathVariable("name") String name, Model model) {
        try { model.addAttribute("dataTitle", "Suppliers by Name: " + name); model.addAttribute("dataList", apiService.getSuppliersByName(name)); }
        catch (Exception e) { model.addAttribute("dataTitle", "Error"); model.addAttribute("errorMessage", "Failed: " + e.getMessage()); }
        model.addAttribute("backUrl", "/member5"); model.addAttribute("memberName", "Member 5");
        return "results";
    }

    @GetMapping("/member5/suppliers/search/contactPerson/{contactPerson}")
    public String searchSuppliersByContactPerson(@PathVariable("contactPerson") String contactPerson, Model model) {
        try { model.addAttribute("dataTitle", "Suppliers by Contact Person: " + contactPerson); model.addAttribute("dataList", apiService.getSuppliersByContactPerson(contactPerson)); }
        catch (Exception e) { model.addAttribute("dataTitle", "Error"); model.addAttribute("errorMessage", "Failed: " + e.getMessage()); }
        model.addAttribute("backUrl", "/member5"); model.addAttribute("memberName", "Member 5");
        return "results";
    }

    @GetMapping("/member5/suppliers/search/phone/{phone}")
    public String searchSuppliersByPhone(@PathVariable("phone") String phone, Model model) {
        try { model.addAttribute("dataTitle", "Suppliers by Phone: " + phone); model.addAttribute("dataList", apiService.getSuppliersByPhone(phone)); }
        catch (Exception e) { model.addAttribute("dataTitle", "Error"); model.addAttribute("errorMessage", "Failed: " + e.getMessage()); }
        model.addAttribute("backUrl", "/member5"); model.addAttribute("memberName", "Member 5");
        return "results";
    }

    @GetMapping("/member5/suppliers/search/email/{email}")
    public String searchSuppliersByEmail(@PathVariable("email") String email, Model model) {
        try { model.addAttribute("dataTitle", "Suppliers by Email: " + email); model.addAttribute("dataList", apiService.getSuppliersByEmail(email)); }
        catch (Exception e) { model.addAttribute("dataTitle", "Error"); model.addAttribute("errorMessage", "Failed: " + e.getMessage()); }
        model.addAttribute("backUrl", "/member5"); model.addAttribute("memberName", "Member 5");
        return "results";
    }

    @PostMapping("/member5/grooming/add")
    public String addGrooming(@RequestParam Map<String, Object> payload, RedirectAttributes ra) {
        try { stripBlankValues(payload); apiService.addGroomingService(payload); ra.addFlashAttribute("successMsg", "Grooming service added"); }
        catch (Exception e) { ra.addFlashAttribute("errorMsg", "Error: " + e.getMessage()); }
        return "redirect:/member5";
    }

    @PostMapping("/member5/grooming/update")
    public String updateGrooming(@RequestParam Map<String, Object> payload, RedirectAttributes ra) {
        try { Long id = Long.parseLong(payload.remove("id").toString()); stripBlankValues(payload); apiService.updateGroomingService(id, payload); ra.addFlashAttribute("successMsg", "Grooming service updated"); }
        catch (Exception e) { ra.addFlashAttribute("errorMsg", "Error: " + e.getMessage()); }
        return "redirect:/member5";
    }

    @PostMapping("/member5/suppliers/add")
    public String addSupplier(@RequestParam Map<String, Object> payload, RedirectAttributes ra) {
        try {
            stripBlankValues(payload);
            java.util.Map<String, Object> address = new java.util.HashMap<>();
            if (payload.containsKey("street") && !payload.get("street").toString().isEmpty()) address.put("street", payload.remove("street"));
            if (payload.containsKey("city") && !payload.get("city").toString().isEmpty()) address.put("city", payload.remove("city"));
            if (payload.containsKey("state") && !payload.get("state").toString().isEmpty()) address.put("state", payload.remove("state"));
            if (payload.containsKey("zipCode") && !payload.get("zipCode").toString().isEmpty()) address.put("zipCode", payload.remove("zipCode"));
            if (!address.isEmpty()) payload.put("address", address);
            apiService.addSupplier(payload);
            ra.addFlashAttribute("successMsg", "Supplier added");
        } catch (Exception e) { ra.addFlashAttribute("errorMsg", "Error: " + e.getMessage()); }
        return "redirect:/member5";
    }

    @PostMapping("/member5/suppliers/update")
    public String updateSupplier(@RequestParam Map<String, Object> payload, RedirectAttributes ra) {
        try {
            Long id = Long.parseLong(payload.remove("id").toString());
            stripBlankValues(payload);
            java.util.Map<String, Object> address = new java.util.HashMap<>();
            if (payload.containsKey("street") && !payload.get("street").toString().isEmpty()) address.put("street", payload.remove("street"));
            if (payload.containsKey("city") && !payload.get("city").toString().isEmpty()) address.put("city", payload.remove("city"));
            if (payload.containsKey("state") && !payload.get("state").toString().isEmpty()) address.put("state", payload.remove("state"));
            if (payload.containsKey("zipCode") && !payload.get("zipCode").toString().isEmpty()) address.put("zipCode", payload.remove("zipCode"));
            if (!address.isEmpty()) payload.put("address", address);
            apiService.updateSupplier(id, payload);
            ra.addFlashAttribute("successMsg", "Supplier updated");
        } catch (Exception e) { ra.addFlashAttribute("errorMsg", "Error: " + e.getMessage()); }
        return "redirect:/member5";
    }
}
