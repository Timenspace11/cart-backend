# Order-Cart Service API Endpoints

Base URL: `http://localhost:8082` (assuming default port)

## Cart Endpoints

### 1. Get Cart by User ID
- **Method**: GET
- **URL**: `/api/carts/{userId}`
- **Description**: Retrieve the cart for a specific user. Creates an empty cart if none exists.
- **Path Parameters**:
  - `userId` (Long): ID of the user
- **Response**: `CartResponseDto`

### 2. Create Cart
- **Method**: POST
- **URL**: `/api/carts`
- **Description**: Create a new cart.
- **Request Body**: `CartRequestDto`
- **Response**: `CartResponseDto`

### 3. Update Cart
- **Method**: PUT
- **URL**: `/api/carts/{id}`
- **Description**: Update an existing cart.
- **Path Parameters**:
  - `id` (Long): Cart ID
- **Request Body**: `CartRequestDto`
- **Response**: `CartResponseDto`

### 4. Delete Cart
- **Method**: DELETE
- **URL**: `/api/carts/{id}`
- **Description**: Delete a cart.
- **Path Parameters**:
  - `id` (Long): Cart ID
- **Response**: No content

### 5. Add Item to Cart
- **Method**: POST
- **URL**: `/api/carts/{cartId}/items`
- **Description**: Add an item to the cart.
- **Path Parameters**:
  - `cartId` (Long): Cart ID
- **Request Body**: `CartItemRequestDto`
- **Response**: `CartResponseDto`

### 6. Update Item in Cart
- **Method**: PUT
- **URL**: `/api/carts/{cartId}/items/{itemId}`
- **Description**: Update a specific item in the cart.
- **Path Parameters**:
  - `cartId` (Long): Cart ID
  - `itemId` (Long): Item ID
- **Request Body**: `CartItemRequestDto`
- **Response**: `CartResponseDto`

### 7. Remove Item from Cart
- **Method**: DELETE
- **URL**: `/api/carts/{cartId}/items/{itemId}`
- **Description**: Remove an item from the cart.
- **Path Parameters**:
  - `cartId` (Long): Cart ID
  - `itemId` (Long): Item ID
- **Response**: `CartResponseDto`

## Order Endpoints

### 1. Get Orders by User ID
- **Method**: GET
- **URL**: `/api/orders/user/{userId}`
- **Description**: Retrieve all orders for a specific user.
- **Path Parameters**:
  - `userId` (Long): ID of the user
- **Response**: List of `OrderResponseDto`

### 2. Get Order by ID
- **Method**: GET
- **URL**: `/api/orders/{id}`
- **Description**: Retrieve a specific order by ID.
- **Path Parameters**:
  - `id` (Long): Order ID
- **Response**: `OrderResponseDto`

### 3. Create Order
- **Method**: POST
- **URL**: `/api/orders`
- **Description**: Create a new order.
- **Request Body**: `OrderRequestDto`
- **Response**: `OrderResponseDto`

### 4. Update Order
- **Method**: PUT
- **URL**: `/api/orders/{id}`
- **Description**: Update an existing order.
- **Path Parameters**:
  - `id` (Long): Order ID
- **Request Body**: `OrderRequestDto`
- **Response**: `OrderResponseDto`

### 5. Delete Order
- **Method**: DELETE
- **URL**: `/api/orders/{id}`
- **Description**: Delete an order.
- **Path Parameters**:
  - `id` (Long): Order ID
- **Response**: No content