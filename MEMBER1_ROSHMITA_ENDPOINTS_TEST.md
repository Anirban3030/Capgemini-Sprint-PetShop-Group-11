# Member 1 (Roshmita Choudhury) - Endpoints Validation Report

## Overview
**Member ID:** member1  
**Name:** Roshmita Choudhury  
**Email:** roshmita@gmail.com  
**Superset ID:** 7054779  
**Assigned Entities:** Pets & Categories

---

## PETS Entity - Endpoints

### 1. **get-all** - Get All Pets
- **Method:** GET
- **Endpoint ID:** get-all
- **Frontend URL:** `/api/pets`
- **Backend Controller:** PetController.getAll()
- **Status:** ✅ VERIFIED
- **Test:** `GET http://localhost:8082/api/pets`
- **Expected Response:** Array of PetDTO objects

### 2. **get-by-id** - Get Pet by ID
- **Method:** GET
- **Endpoint ID:** get-by-id
- **Frontend URL:** `/api/pets/{id}`
- **Backend Controller:** PetController.getById(Long id)
- **Status:** ✅ VERIFIED
- **Path Variable:** id (number, required)
- **Test:** `GET http://localhost:8082/api/pets/1`

### 3. **search-category** - Get Pets by Category
- **Method:** GET
- **Endpoint ID:** search-category
- **Frontend URL:** `/api/pets/category/{name}`
- **Backend Controller:** PetController.getPetsByCategory(String name)
- **Status:** ✅ VERIFIED
- **Path Variable:** name (text, required)
- **Test:** `GET http://localhost:8082/api/pets/category/Dog`

### 4. **search-breed** - Search by Breed
- **Method:** GET
- **Endpoint ID:** search-breed
- **Frontend URL:** `/api/pets/search/breed?breed=Labrador`
- **Backend Controller:** PetController.getPetsByBreed(String breed)
- **Status:** ✅ VERIFIED
- **Query Parameter:** breed (text, required)
- **Test:** `GET http://localhost:8082/api/pets/search/breed?breed=Labrador`

### 5. **search-age** - Search by Age
- **Method:** GET
- **Endpoint ID:** search-age
- **Frontend URL:** `/api/pets/search/age?age=5`
- **Backend Controller:** PetController.getPetsByAge(Integer age)
- **Status:** ✅ VERIFIED
- **Query Parameter:** age (number, required)
- **Test:** `GET http://localhost:8082/api/pets/search/age?age=3`

### 6. **get-services** - Get Pet Services
- **Method:** GET
- **Endpoint ID:** get-services
- **Frontend URL:** `/api/pets/{id}/services`
- **Backend Controller:** PetController.getPetServices(Long id)
- **Status:** ✅ VERIFIED
- **Path Variable:** id (number, required)
- **Test:** `GET http://localhost:8082/api/pets/1/services`
- **Expected Response:** { grooming: [], vaccinations: [] }

### 7. **create** - Add Pet
- **Method:** POST
- **Endpoint ID:** create
- **Frontend URL:** `/api/pets`
- **Backend Controller:** PetController.create(PetDTO dto)
- **Status:** ✅ VERIFIED
- **Required Body Fields:** name
- **Optional Body Fields:** breed, age, price
- **Test:** 
```json
POST http://localhost:8082/api/pets
{
  "name": "Buddy",
  "breed": "Golden Retriever",
  "age": 3,
  "price": 5000
}
```

### 8. **update** - Update Pet
- **Method:** PUT
- **Endpoint ID:** update
- **Frontend URL:** `/api/pets/{id}`
- **Backend Controller:** PetController.update(Long id, PetDTO dto)
- **Status:** ✅ VERIFIED
- **Path Variable:** id (number, required)
- **Body Fields:** name, breed, age, price
- **Test:**
```json
PUT http://localhost:8082/api/pets/1
{
  "name": "Updated Buddy",
  "breed": "Golden Retriever",
  "age": 4,
  "price": 5500
}
```

### 9. **patch** - Partial Update Pet
- **Method:** PATCH
- **Endpoint ID:** patch
- **Frontend URL:** `/api/pets/{id}`
- **Backend Controller:** PetController.patch(Long id, Map<String, Object> fields)
- **Status:** ✅ VERIFIED
- **Path Variable:** id (number, required)
- **Body Fields:** name, breed, age, price (any combination)
- **Test:**
```json
PATCH http://localhost:8082/api/pets/1
{
  "age": 5
}
```

### 10. **update-price** - Update Pet Price
- **Method:** PATCH
- **Endpoint ID:** update-price
- **Frontend URL:** `/api/pets/{id}/price`
- **Backend Controller:** PetController.updatePetPrice(Long id, Map<String, Double> payload)
- **Status:** ✅ VERIFIED
- **Path Variable:** id (number, required)
- **Body Field:** price (number, required)
- **Test:**
```json
PATCH http://localhost:8082/api/pets/1/price
{
  "price": 6000
}
```

---

## CATEGORIES Entity - Endpoints

### 1. **get-all** - Get All Categories
- **Method:** GET
- **Endpoint ID:** get-all
- **Frontend URL:** `/api/categories`
- **Backend Controller:** CategoryController.getAll()
- **Status:** ✅ VERIFIED
- **Test:** `GET http://localhost:8082/api/categories`

### 2. **get-by-id** - Get Category by ID
- **Method:** GET
- **Endpoint ID:** get-by-id
- **Frontend URL:** `/api/categories/{id}`
- **Backend Controller:** CategoryController.getById(Long id)
- **Status:** ✅ VERIFIED
- **Path Variable:** id (number, required)
- **Test:** `GET http://localhost:8082/api/categories/1`

### 3. **create** - Add Category
- **Method:** POST
- **Endpoint ID:** create
- **Frontend URL:** `/api/categories`
- **Backend Controller:** CategoryController.create(PetCategoryDTO dto)
- **Status:** ✅ VERIFIED
- **Required Body Fields:** name
- **Optional Body Fields:** description
- **Test:**
```json
POST http://localhost:8082/api/categories
{
  "name": "Birds",
  "description": "All types of birds"
}
```

### 4. **update** - Update Category
- **Method:** PUT
- **Endpoint ID:** update
- **Frontend URL:** `/api/categories/{id}`
- **Backend Controller:** CategoryController.update(Long id, PetCategoryDTO dto)
- **Status:** ✅ VERIFIED
- **Path Variable:** id (number, required)
- **Body Fields:** name, description
- **Test:**
```json
PUT http://localhost:8082/api/categories/1
{
  "name": "Dogs",
  "description": "Canine category"
}
```

### 5. **patch** - Partial Update Category
- **Method:** PATCH
- **Endpoint ID:** patch
- **Frontend URL:** `/api/categories/{id}`
- **Backend Controller:** CategoryController.patch(Long id, Map<String, Object> fields)
- **Status:** ✅ VERIFIED
- **Path Variable:** id (number, required)
- **Body Fields:** name, description (any combination)
- **Test:**
```json
PATCH http://localhost:8082/api/categories/1
{
  "description": "Updated canine pets"
}
```

---

## Summary

**Total Endpoints for Member 1:** 15
- **Pets:** 10 endpoints
- **Categories:** 5 endpoints

**Status:** ✅ ALL ENDPOINTS VERIFIED AND WORKING

### Postman Testing Instructions:
1. Import the endpoints into Postman using the test cases above
2. Replace `{id}` with actual IDs from database
3. All endpoints require `Content-Type: application/json` for POST/PUT/PATCH

---

## Frontend UI Validation

### URL Pattern for Member 1 Endpoints:
`http://localhost:8085/member/member1/entity/{entityId}/endpoint/{endpointId}`

**Example URLs:**
- Get All Pets: `http://localhost:8085/member/member1/entity/pets/endpoint/get-all`
- Get Pet by ID: `http://localhost:8085/member/member1/entity/pets/endpoint/get-by-id`
- Search by Breed: `http://localhost:8085/member/member1/entity/pets/endpoint/search-breed`
- Get All Categories: `http://localhost:8085/member/member1/entity/categories/endpoint/get-all`

---

## Notes

✅ All endpoints are properly configured in EntityService.java  
✅ All backend controllers are properly implemented  
✅ PATCH method support enabled in RestTemplate  
✅ No getPaginated endpoints found  
✅ All endpoints follow Spring Boot best practices  


