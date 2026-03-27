package com.petshop.frontend.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.petshop.frontend.service.ApiService;

@Controller
public class HomeController {

    @Autowired
    private ApiService apiService;

    @GetMapping("/")
    public String home() {
        return "index";
    }

    // ==================== Member 1 ====================
    @GetMapping("/member1")
    public String member1(Model model) {
        return "member1";
    }

    @GetMapping("/member1/pets")
    public String getPets(Model model) {
        model.addAttribute("dataTitle", "All Pets");
        model.addAttribute("dataList", apiService.getPets());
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
            model.addAttribute("dataTitle", "Error: " + e.getMessage());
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
            model.addAttribute("dataTitle", "Error: " + e.getMessage());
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
            model.addAttribute("dataTitle", "Error: " + e.getMessage());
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
            model.addAttribute("dataTitle", "Error: " + e.getMessage());
        }
        model.addAttribute("backUrl", "/member1");
        model.addAttribute("memberName", "Member 1");
        return "results";
    }

    @PostMapping("/member1/pets/add")
    public String addPet(@RequestParam Map<String, Object> payload, RedirectAttributes redirectAttributes) {
        try {
            apiService.addPet(payload);
            redirectAttributes.addFlashAttribute("successMsg", "Pet added successfully");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMsg", "Failed to add pet: " + e.getMessage());
        }
        return "redirect:/member1";
    }

    @PostMapping("/member1/pets/update")
    public String updatePet(@RequestParam Map<String, Object> payload, RedirectAttributes redirectAttributes) {
        try {
            Long id = Long.parseLong(payload.remove("id").toString());
            apiService.updatePet(id, payload);
            redirectAttributes.addFlashAttribute("successMsg", "Pet updated successfully");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMsg", "Failed to update pet: " + e.getMessage());
        }
        return "redirect:/member1";
    }

    // ==================== Member 2 ====================
    @GetMapping("/member2")
    public String member2(Model model) {
        return "member2";
    }

    @GetMapping("/member2/employees")
    public String getAllEmployees(Model model) {
        model.addAttribute("dataTitle", "All Employees");
        model.addAttribute("dataList", apiService.getEmployees());
        model.addAttribute("backUrl", "/member2");
        model.addAttribute("memberName", "Member 2");
        return "results";
    }

    @GetMapping("/member2/addresses")
    public String getAllAddresses(Model model) {
        model.addAttribute("dataTitle", "All Addresses");
        model.addAttribute("dataList", apiService.getAddresses());
        model.addAttribute("backUrl", "/member2");
        model.addAttribute("memberName", "Member 2");
        return "results";
    }

    @GetMapping("/member2/employees/search/firstName/{name}")
    public String searchEmployeeByFirstName(@PathVariable("name") String name, Model model) {
        model.addAttribute("dataTitle", "Employees by First Name: " + name);
        model.addAttribute("dataList", apiService.getEmployeesByFirstName(name));
        model.addAttribute("backUrl", "/member2");
        model.addAttribute("memberName", "Member 2");
        return "results";
    }

    @GetMapping("/member2/employees/search/lastName/{name}")
    public String searchEmployeeByLastName(@PathVariable("name") String name, Model model) {
        model.addAttribute("dataTitle", "Employees by Last Name: " + name);
        model.addAttribute("dataList", apiService.getEmployeesByLastName(name));
        model.addAttribute("backUrl", "/member2");
        model.addAttribute("memberName", "Member 2");
        return "results";
    }

    @GetMapping("/member2/employees/search/email/{email}")
    public String searchEmployeeByEmail(@PathVariable("email") String email, Model model) {
        model.addAttribute("dataTitle", "Employees by Email: " + email);
        model.addAttribute("dataList", apiService.getEmployeesByEmail(email));
        model.addAttribute("backUrl", "/member2");
        model.addAttribute("memberName", "Member 2");
        return "results";
    }

    @GetMapping("/member2/employees/search/phone/{phone}")
    public String searchEmployeeByPhone(@PathVariable("phone") String phone, Model model) {
        model.addAttribute("dataTitle", "Employees by Phone: " + phone);
        model.addAttribute("dataList", apiService.getEmployeesByPhone(phone));
        model.addAttribute("backUrl", "/member2");
        model.addAttribute("memberName", "Member 2");
        return "results";
    }

    @GetMapping("/member2/addresses/search/street/{street}")
    public String searchAddressByStreet(@PathVariable("street") String street, Model model) {
        model.addAttribute("dataTitle", "Addresses by Street: " + street);
        model.addAttribute("dataList", apiService.getAddressesByStreet(street));
        model.addAttribute("backUrl", "/member2");
        model.addAttribute("memberName", "Member 2");
        return "results";
    }

    @GetMapping("/member2/addresses/search/city/{city}")
    public String searchAddressByCity(@PathVariable("city") String city, Model model) {
        model.addAttribute("dataTitle", "Addresses by City: " + city);
        model.addAttribute("dataList", apiService.getAddressesByCity(city));
        model.addAttribute("backUrl", "/member2");
        model.addAttribute("memberName", "Member 2");
        return "results";
    }

    @GetMapping("/member2/addresses/search/state/{state}")
    public String searchAddressByState(@PathVariable("state") String state, Model model) {
        model.addAttribute("dataTitle", "Addresses by State: " + state);
        model.addAttribute("dataList", apiService.getAddressesByState(state));
        model.addAttribute("backUrl", "/member2");
        model.addAttribute("memberName", "Member 2");
        return "results";
    }

    @GetMapping("/member2/addresses/search/zipcode/{zipcode}")
    public String searchAddressByZipcode(@PathVariable("zipcode") String zipcode, Model model) {
        model.addAttribute("dataTitle", "Addresses by Zipcode: " + zipcode);
        model.addAttribute("dataList", apiService.getAddressesByZipcode(zipcode));
        model.addAttribute("backUrl", "/member2");
        model.addAttribute("memberName", "Member 2");
        return "results";
    }

    @PostMapping("/member2/employees/add")
    public String addEmployee(@RequestParam Map<String, Object> payload, RedirectAttributes redirectAttributes) {
        try {
            apiService.addEmployee(payload);
            redirectAttributes.addFlashAttribute("successMsg", "Employee added successfully");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMsg", "Failed to add employee: " + e.getMessage());
        }
        return "redirect:/member2";
    }

    @PostMapping("/member2/employees/update")
    public String updateEmployee(@RequestParam Map<String, Object> payload, RedirectAttributes redirectAttributes) {
        try {
            Long id = Long.parseLong(payload.remove("id").toString());
            apiService.updateEmployee(id, payload);
            redirectAttributes.addFlashAttribute("successMsg", "Employee updated successfully");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMsg", "Failed to update employee: " + e.getMessage());
        }
        return "redirect:/member2";
    }

    @PostMapping("/member2/addresses/add")
    public String addAddress(@RequestParam Map<String, Object> payload, RedirectAttributes redirectAttributes) {
        try {
            apiService.addAddress(payload);
            redirectAttributes.addFlashAttribute("successMsg", "Address added successfully");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMsg", "Failed to add address: " + e.getMessage());
        }
        return "redirect:/member2";
    }

    @PostMapping("/member2/addresses/update")
    public String updateAddress(@RequestParam Map<String, Object> payload, RedirectAttributes redirectAttributes) {
        try {
            Long id = Long.parseLong(payload.remove("id").toString());
            apiService.updateAddress(id, payload);
            redirectAttributes.addFlashAttribute("successMsg", "Address updated successfully");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMsg", "Failed to update address: " + e.getMessage());
        }
        return "redirect:/member2";
    }

    // ==================== Member 3 ====================
    @GetMapping("/member3")
    public String member3(Model model) {
        return "member3";
    }

    @GetMapping("/member3/customers")
    public String getCustomers(Model model) {
        model.addAttribute("dataTitle", "All Customers");
        model.addAttribute("dataList", apiService.getCustomers());
        model.addAttribute("backUrl", "/member3");
        model.addAttribute("memberName", "Member 3");
        return "results";
    }

    @GetMapping("/member3/customers/{id}")
    public String getCustomer(@PathVariable("id") Long id, Model model) {
        model.addAttribute("dataTitle", "Customer Details");
        model.addAttribute("singleData", apiService.getCustomer(id));
        model.addAttribute("backUrl", "/member3");
        model.addAttribute("memberName", "Member 3");
        return "results";
    }

    @GetMapping("/member3/customers/{id}/transactions")
    public String getTransactions(@PathVariable("id") Long id, Model model) {
        model.addAttribute("dataTitle", "Transactions for Customer " + id);
        model.addAttribute("dataList", apiService.getCustomerTransactions(id));
        model.addAttribute("backUrl", "/member3");
        model.addAttribute("memberName", "Member 3");
        return "results";
    }

    @GetMapping("/member3/transactions")
    public String getAllTransactions(Model model) {
        model.addAttribute("dataTitle", "All Transactions");
        model.addAttribute("dataList", apiService.getAllTransactions());
        model.addAttribute("backUrl", "/member3");
        model.addAttribute("memberName", "Member 3");
        return "results";
    }

    @GetMapping("/member3/transactions/search/status/{status}")
    public String searchTransactionByStatus(@PathVariable("status") String status, Model model) {
        model.addAttribute("dataTitle", "Transactions by Status: " + status);
        model.addAttribute("dataList", apiService.getTransactionsByStatus(status));
        model.addAttribute("backUrl", "/member3");
        model.addAttribute("memberName", "Member 3");
        return "results";
    }

    @GetMapping("/member3/transactions/search/pet/{petId}")
    public String searchTransactionByPet(@PathVariable("petId") Long petId, Model model) {
        model.addAttribute("dataTitle", "Transactions by Pet ID: " + petId);
        model.addAttribute("dataList", apiService.getTransactionsByPet(petId));
        model.addAttribute("backUrl", "/member3");
        model.addAttribute("memberName", "Member 3");
        return "results";
    }

    @GetMapping("/member3/transactions/search/date/{date}")
    public String searchTransactionByDate(@PathVariable("date") String date, Model model) {
        model.addAttribute("dataTitle", "Transactions by Date: " + date);
        model.addAttribute("dataList", apiService.getTransactionsByDate(date));
        model.addAttribute("backUrl", "/member3");
        model.addAttribute("memberName", "Member 3");
        return "results";
    }

    @GetMapping("/member3/customers/search/firstName/{name}")
    public String searchCustomerByFirstName(@PathVariable("name") String name, Model model) {
        model.addAttribute("dataTitle", "Customers by First Name: " + name);
        model.addAttribute("dataList", apiService.getCustomersByFirstName(name));
        model.addAttribute("backUrl", "/member3");
        model.addAttribute("memberName", "Member 3");
        return "results";
    }

    @GetMapping("/member3/customers/search/lastName/{name}")
    public String searchCustomerByLastName(@PathVariable("name") String name, Model model) {
        model.addAttribute("dataTitle", "Customers by Last Name: " + name);
        model.addAttribute("dataList", apiService.getCustomersByLastName(name));
        model.addAttribute("backUrl", "/member3");
        model.addAttribute("memberName", "Member 3");
        return "results";
    }

    @GetMapping("/member3/customers/search/email/{email}")
    public String searchCustomerByEmail(@PathVariable("email") String email, Model model) {
        model.addAttribute("dataTitle", "Customers by Email: " + email);
        model.addAttribute("dataList", apiService.getCustomersByEmail(email));
        model.addAttribute("backUrl", "/member3");
        model.addAttribute("memberName", "Member 3");
        return "results";
    }

    @GetMapping("/member3/customers/search/phone/{phone}")
    public String searchCustomerByPhone(@PathVariable("phone") String phone, Model model) {
        model.addAttribute("dataTitle", "Customers by Phone: " + phone);
        model.addAttribute("dataList", apiService.getCustomersByPhone(phone));
        model.addAttribute("backUrl", "/member3");
        model.addAttribute("memberName", "Member 3");
        return "results";
    }

    @PostMapping("/member3/customers/add")
    public String addCustomer(@RequestParam Map<String, Object> payload, RedirectAttributes redirectAttributes) {
        try {
            apiService.addCustomer(payload);
            redirectAttributes.addFlashAttribute("successMsg", "Customer added successfully");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMsg", "Failed to add customer: " + e.getMessage());
        }
        return "redirect:/member3";
    }

    @PostMapping("/member3/customers/update")
    public String updateCustomer(@RequestParam Map<String, Object> payload, RedirectAttributes redirectAttributes) {
        try {
            Long id = Long.parseLong(payload.remove("id").toString());
            apiService.updateCustomer(id, payload);
            redirectAttributes.addFlashAttribute("successMsg", "Customer updated successfully");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMsg", "Failed to update customer: " + e.getMessage());
        }
        return "redirect:/member3";
    }

    @PostMapping("/member3/transactions/add")
    public String addTransaction(@RequestParam Map<String, Object> payload, RedirectAttributes redirectAttributes) {
        try {
            apiService.addTransaction(payload);
            redirectAttributes.addFlashAttribute("successMsg", "Transaction added successfully");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMsg", "Failed to add transaction: " + e.getMessage());
        }
        return "redirect:/member3";
    }

    @PostMapping("/member3/transactions/update")
    public String updateTransaction(@RequestParam Map<String, Object> payload, RedirectAttributes redirectAttributes) {
        try {
            Long id = Long.parseLong(payload.remove("id").toString());
            apiService.updateTransaction(id, payload);
            redirectAttributes.addFlashAttribute("successMsg", "Transaction updated successfully");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMsg", "Failed to update transaction: " + e.getMessage());
        }
        return "redirect:/member3";
    }

    // Cross-search endpoints
    @GetMapping("/member3/search/customers-by-product/{productName}")
    public String searchCustomersByProduct(@PathVariable("productName") String productName, Model model) {
        model.addAttribute("dataTitle", "Customers who purchased: " + productName);
        model.addAttribute("dataList", apiService.getCustomersByProductName(productName));
        model.addAttribute("backUrl", "/member3");
        model.addAttribute("memberName", "Member 3");
        return "results";
    }

    @GetMapping("/member3/search/products-by-customer/{customerName}")
    public String searchProductsByCustomer(@PathVariable("customerName") String customerName, Model model) {
        model.addAttribute("dataTitle", "Products purchased by: " + customerName);
        model.addAttribute("dataList", apiService.getProductsByCustomerName(customerName));
        model.addAttribute("backUrl", "/member3");
        model.addAttribute("memberName", "Member 3");
        return "results";
    }

    // ==================== Member 4 ====================
    @GetMapping("/member4")
    public String member4(Model model) {
        return "member4";
    }

    @GetMapping("/member4/food")
    public String getFood(Model model) {
        model.addAttribute("dataTitle", "Pet Food Inventory");
        model.addAttribute("dataList", apiService.getFood());
        model.addAttribute("backUrl", "/member4");
        model.addAttribute("memberName", "Member 4");
        return "results";
    }

    @GetMapping("/member4/food/{id}")
    public String getFoodById(@PathVariable("id") Long id, Model model) {
        try {
            model.addAttribute("dataTitle", "Food Details");
            model.addAttribute("singleData", apiService.getFood(id));
        } catch (Exception e) {
            model.addAttribute("dataTitle", "Error: Food not found.");
        }
        model.addAttribute("backUrl", "/member4");
        model.addAttribute("memberName", "Member 4");
        return "results";
    }

    @PostMapping("/member4/food/add")
    public String addFood(@RequestParam Map<String, Object> payload, RedirectAttributes redirectAttributes) {
        try {
            apiService.addPetFood(payload);
            redirectAttributes.addFlashAttribute("successMsg", "Pet Food added successfully!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMsg", "Error adding food: " + e.getMessage());
        }
        return "redirect:/member4";
    }

    @PostMapping("/member4/food/update")
    public String updateFood(@RequestParam Map<String, Object> payload, RedirectAttributes redirectAttributes) {
        try {
            Long id = Long.parseLong(payload.remove("id").toString());
            apiService.updatePetFood(id, payload);
            redirectAttributes.addFlashAttribute("successMsg", "Pet Food updated successfully!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMsg", "Error updating food: " + e.getMessage());
        }
        return "redirect:/member4";
    }

    @GetMapping("/member4/pets/{id}/vaccinations")
    public String getVaccinations(@PathVariable("id") Long id, Model model) {
        model.addAttribute("dataTitle", "Vaccinations for Pet " + id);
        model.addAttribute("dataList", apiService.getPetVaccinations(id));
        model.addAttribute("backUrl", "/member4");
        model.addAttribute("memberName", "Member 4");
        return "results";
    }

    @GetMapping("/member4/vaccinations")
    public String getAllVaccinations(Model model) {
        model.addAttribute("dataTitle", "All Vaccinations");
        model.addAttribute("dataList", apiService.getAllVaccinations());
        model.addAttribute("backUrl", "/member4");
        model.addAttribute("memberName", "Member 4");
        return "results";
    }

    @PostMapping("/member4/vaccinations/add")
    public String addVaccination(@RequestParam Map<String, Object> payload, RedirectAttributes redirectAttributes) {
        try {
            apiService.addVaccination(payload);
            redirectAttributes.addFlashAttribute("successMsg", "Vaccination added successfully!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMsg", "Error: " + e.getMessage());
        }
        return "redirect:/member4";
    }

    @PostMapping("/member4/vaccinations/update")
    public String updateVaccination(@RequestParam Map<String, Object> payload, RedirectAttributes redirectAttributes) {
        try {
            Long id = Long.parseLong(payload.remove("id").toString());
            apiService.updateVaccination(id, payload);
            redirectAttributes.addFlashAttribute("successMsg", "Vaccination updated successfully!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMsg", "Error: " + e.getMessage());
        }
        return "redirect:/member4";
    }

    @GetMapping("/member4/vaccinations/search/name/{name}")
    public String searchVaccinationsByName(@PathVariable("name") String name, Model model) {
        model.addAttribute("dataTitle", "Vaccinations by Name: " + name);
        model.addAttribute("dataList", apiService.getVaccinationsByName(name));
        model.addAttribute("backUrl", "/member4");
        model.addAttribute("memberName", "Member 4");
        return "results";
    }

    @GetMapping("/member4/vaccinations/search/availability/{availability}")
    public String searchVaccinationsByAvailability(@PathVariable("availability") Boolean availability, Model model) {
        model.addAttribute("dataTitle", "Vaccinations by Availability: " + availability);
        model.addAttribute("dataList", apiService.getVaccinationsByAvailability(availability));
        model.addAttribute("backUrl", "/member4");
        model.addAttribute("memberName", "Member 4");
        return "results";
    }

    @GetMapping("/member4/petfood/search/name/{name}")
    public String searchPetFoodByName(@PathVariable("name") String name, Model model) {
        model.addAttribute("dataTitle", "Pet Food by Name: " + name);
        model.addAttribute("dataList", apiService.getPetFoodByName(name));
        model.addAttribute("backUrl", "/member4");
        model.addAttribute("memberName", "Member 4");
        return "results";
    }

    @GetMapping("/member4/petfood/search/brand/{brand}")
    public String searchPetFoodByBrand(@PathVariable("brand") String brand, Model model) {
        model.addAttribute("dataTitle", "Pet Food by Brand: " + brand);
        model.addAttribute("dataList", apiService.getPetFoodByBrand(brand));
        model.addAttribute("backUrl", "/member4");
        model.addAttribute("memberName", "Member 4");
        return "results";
    }

    @GetMapping("/member4/petfood/search/type/{type}")
    public String searchPetFoodByType(@PathVariable("type") String type, Model model) {
        model.addAttribute("dataTitle", "Pet Food by Type: " + type);
        model.addAttribute("dataList", apiService.getPetFoodByType(type));
        model.addAttribute("backUrl", "/member4");
        model.addAttribute("memberName", "Member 4");
        return "results";
    }

    @GetMapping("/member4/petfood/search/quantity/{quantity}")
    public String searchPetFoodByQuantity(@PathVariable("quantity") Integer quantity, Model model) {
        model.addAttribute("dataTitle", "Pet Food by Quantity: " + quantity);
        model.addAttribute("dataList", apiService.getPetFoodByQuantity(quantity));
        model.addAttribute("backUrl", "/member4");
        model.addAttribute("memberName", "Member 4");
        return "results";
    }

    // ==================== Member 5 ====================
    @GetMapping("/member5")
    public String member5(Model model) {
        return "member5";
    }

    @GetMapping("/member5/suppliers")
    public String getSuppliers(Model model) {
        model.addAttribute("dataTitle", "All Suppliers");
        model.addAttribute("dataList", apiService.getSuppliers());
        model.addAttribute("backUrl", "/member5");
        model.addAttribute("memberName", "Member 5");
        return "results";
    }

    @GetMapping("/member5/suppliers/{id}")
    public String getSupplierById(@PathVariable("id") Long id, Model model) {
        try {
            model.addAttribute("dataTitle", "Supplier Details");
            model.addAttribute("singleData", apiService.getSupplier(id));
        } catch (Exception e) {
            model.addAttribute("dataTitle", "Error: Supplier not found.");
        }
        model.addAttribute("backUrl", "/member5");
        model.addAttribute("memberName", "Member 5");
        return "results";
    }

    @GetMapping("/member5/grooming")
    public String getAllGrooming(Model model) {
        model.addAttribute("dataTitle", "All Grooming Services");
        model.addAttribute("dataList", apiService.getAllGroomingServices());
        model.addAttribute("backUrl", "/member5");
        model.addAttribute("memberName", "Member 5");
        return "results";
    }

    @GetMapping("/member5/grooming/search/name/{name}")
    public String searchGroomingByName(@PathVariable("name") String name, Model model) {
        model.addAttribute("dataTitle", "Grooming Services by Name: " + name);
        model.addAttribute("dataList", apiService.getGroomingServicesByName(name));
        model.addAttribute("backUrl", "/member5");
        model.addAttribute("memberName", "Member 5");
        return "results";
    }

    @GetMapping("/member5/grooming/search/price/{price}")
    public String searchGroomingByPrice(@PathVariable("price") Double price, Model model) {
        model.addAttribute("dataTitle", "Grooming Services by Price: " + price);
        model.addAttribute("dataList", apiService.getGroomingServicesByPrice(price));
        model.addAttribute("backUrl", "/member5");
        model.addAttribute("memberName", "Member 5");
        return "results";
    }

    @GetMapping("/member5/grooming/search/availability/{availability}")
    public String searchGroomingByAvailability(@PathVariable("availability") Boolean availability, Model model) {
        model.addAttribute("dataTitle", "Grooming Services by Availability: " + availability);
        model.addAttribute("dataList", apiService.getGroomingServicesByAvailability(availability));
        model.addAttribute("backUrl", "/member5");
        model.addAttribute("memberName", "Member 5");
        return "results";
    }

    @GetMapping("/member5/suppliers/search/name/{name}")
    public String searchSuppliersByName(@PathVariable("name") String name, Model model) {
        model.addAttribute("dataTitle", "Suppliers by Name: " + name);
        model.addAttribute("dataList", apiService.getSuppliersByName(name));
        model.addAttribute("backUrl", "/member5");
        model.addAttribute("memberName", "Member 5");
        return "results";
    }

    @GetMapping("/member5/suppliers/search/contactPerson/{contactPerson}")
    public String searchSuppliersByContactPerson(@PathVariable("contactPerson") String contactPerson, Model model) {
        model.addAttribute("dataTitle", "Suppliers by Contact Person: " + contactPerson);
        model.addAttribute("dataList", apiService.getSuppliersByContactPerson(contactPerson));
        model.addAttribute("backUrl", "/member5");
        model.addAttribute("memberName", "Member 5");
        return "results";
    }

    @GetMapping("/member5/suppliers/search/phone/{phone}")
    public String searchSuppliersByPhone(@PathVariable("phone") String phone, Model model) {
        model.addAttribute("dataTitle", "Suppliers by Phone: " + phone);
        model.addAttribute("dataList", apiService.getSuppliersByPhone(phone));
        model.addAttribute("backUrl", "/member5");
        model.addAttribute("memberName", "Member 5");
        return "results";
    }

    @GetMapping("/member5/suppliers/search/email/{email}")
    public String searchSuppliersByEmail(@PathVariable("email") String email, Model model) {
        model.addAttribute("dataTitle", "Suppliers by Email: " + email);
        model.addAttribute("dataList", apiService.getSuppliersByEmail(email));
        model.addAttribute("backUrl", "/member5");
        model.addAttribute("memberName", "Member 5");
        return "results";
    }

    @PostMapping("/member5/grooming/add")
    public String addGrooming(@RequestParam Map<String, Object> payload, RedirectAttributes redirectAttributes) {
        try {
            apiService.addGroomingService(payload);
            redirectAttributes.addFlashAttribute("successMsg", "Grooming service added successfully!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMsg", "Error adding grooming service: " + e.getMessage());
        }
        return "redirect:/member5";
    }

    @PostMapping("/member5/grooming/update")
    public String updateGrooming(@RequestParam Map<String, Object> payload, RedirectAttributes redirectAttributes) {
        try {
            Long id = Long.parseLong(payload.remove("id").toString());
            apiService.updateGroomingService(id, payload);
            redirectAttributes.addFlashAttribute("successMsg", "Grooming service updated successfully!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMsg", "Error updating grooming service: " + e.getMessage());
        }
        return "redirect:/member5";
    }

    @PostMapping("/member5/suppliers/add")
    public String addSupplier(@RequestParam Map<String, Object> payload, RedirectAttributes redirectAttributes) {
        try {
            Map<String, Object> address = new java.util.HashMap<>();
            if (payload.containsKey("street") && !payload.get("street").toString().isEmpty()) {
                address.put("street", payload.remove("street"));
            }
            if (payload.containsKey("city") && !payload.get("city").toString().isEmpty()) {
                address.put("city", payload.remove("city"));
            }
            if (payload.containsKey("state") && !payload.get("state").toString().isEmpty()) {
                address.put("state", payload.remove("state"));
            }
            if (payload.containsKey("zipCode") && !payload.get("zipCode").toString().isEmpty()) {
                address.put("zipCode", payload.remove("zipCode"));
            }
            if (!address.isEmpty()) {
                payload.put("address", address);
            }
            apiService.addSupplier(payload);
            redirectAttributes.addFlashAttribute("successMsg", "Supplier added successfully!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMsg", "Error adding supplier: " + e.getMessage());
        }
        return "redirect:/member5";
    }

    @PostMapping("/member5/suppliers/update")
    public String updateSupplier(@RequestParam Map<String, Object> payload, RedirectAttributes redirectAttributes) {
        try {
            Long id = Long.parseLong(payload.remove("id").toString());
            Map<String, Object> address = new java.util.HashMap<>();
            if (payload.containsKey("street") && !payload.get("street").toString().isEmpty()) {
                address.put("street", payload.remove("street"));
            }
            if (payload.containsKey("city") && !payload.get("city").toString().isEmpty()) {
                address.put("city", payload.remove("city"));
            }
            if (payload.containsKey("state") && !payload.get("state").toString().isEmpty()) {
                address.put("state", payload.remove("state"));
            }
            if (payload.containsKey("zipCode") && !payload.get("zipCode").toString().isEmpty()) {
                address.put("zipCode", payload.remove("zipCode"));
            }
            if (!address.isEmpty()) {
                payload.put("address", address);
            }
            apiService.updateSupplier(id, payload);
            redirectAttributes.addFlashAttribute("successMsg", "Supplier updated successfully!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMsg", "Error updating supplier: " + e.getMessage());
        }
        return "redirect:/member5";
    }
}
