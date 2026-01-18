# Product Service API Endpoints

Base URL: `http://localhost:8080` (assuming default port)

## Product Endpoints

### 1. Get Product by ID
- **Method**: GET
- **URL**: `/products/{productId}`
- **Description**: Retrieve details of a specific product.
- **Path Parameters**:
  - `productId` (Long): ID of the product
- **Response**: Map with product data (placeholder implementation)

### 2. Add Product
- **Method**: POST
- **URL**: `/products/add`
- **Description**: Add a new product.
- **Request Body**: `ProductDto`
- **Response**: Map with response data (placeholder implementation)

### 3. Update Product
- **Method**: PUT
- **URL**: `/products/update`
- **Description**: Update an existing product.
- **Request Body**: `ProductDto`
- **Response**: Map with response data (placeholder implementation)

### 4. Delete Product
- **Method**: DELETE
- **URL**: `/products/delete/{productId}`
- **Description**: Delete a product.
- **Path Parameters**:
  - `productId` (Long): ID of the product
- **Response**: Map with response data (placeholder implementation)

## Category Endpoints

### 1. Create Category
- **Method**: POST
- **URL**: `/api/categories`
- **Description**: Create a new category.
- **Request Body**: `CategoryRequestDto`
- **Response**:
  ```json
  {
    "id": {Long},
    "message": "Category created successfully"
  }
  ```

### 2. Get Category by ID
- **Method**: GET
- **URL**: `/api/categories/{id}`
- **Description**: Retrieve a specific category.
- **Path Parameters**:
  - `id` (Long): Category ID
- **Response**:
  ```json
  {
    "message": "Category retrieved successfully",
    "Category": {CategoryResponseDto}
  }
  ```
  or not found message.

### 3. Get All Categories
- **Method**: GET
- **URL**: `/api/categories`
- **Description**: Retrieve all active categories.
- **Response**:
  ```json
  {
    "categories": [{CategoryResponseDto}, ...]
  }
  ```
  or no categories found.

### 4. Delete Category (Soft Delete - Commented Out)
- **Method**: DELETE
- **URL**: `/api/categories/{id}`
- **Description**: Soft delete a category (currently disabled).
- **Path Parameters**:
  - `id` (Long): Category ID
- **Response**: No content