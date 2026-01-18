# User Service API Endpoints

Base URL: `http://localhost:8081` (assuming default port)

## User Endpoints

### 1. Get User Details
- **Method**: GET
- **URL**: `/users/userDetails`
- **Description**: Retrieve details of a specific user.
- **Query Parameters**:
  - `userId` (Long): ID of the user
- **Response**:
  ```json
  {
    "status": "success",
    "data": {UserDto}
  }
  ```
  or error if not found.

### 2. Add User
- **Method**: PUT
- **URL**: `/users/addUser`
- **Description**: Add a new user.
- **Request Body**: `UserDto`
- **Response**:
  ```json
  {
    "status": "success",
    "data": {UserDto}
  }
  ```

### 3. Update User
- **Method**: PUT
- **URL**: `/users/updateUser`
- **Description**: Update an existing user.
- **Request Body**: `UserDto`
- **Response**:
  ```json
  {
    "status": "success",
    "data": {UserDto}
  }
  ```
  or error if not found.

### 4. Delete User
- **Method**: DELETE
- **URL**: `/users/deleteUser`
- **Description**: Delete a user.
- **Query Parameters**:
  - `userId` (Long): ID of the user
- **Response**:
  ```json
  {
    "status": "success",
    "message": "User deleted successfully"
  }
  ```
  or error if not found.

### 5. Get All Users
- **Method**: GET
- **URL**: `/users/all`
- **Description**: Retrieve all users.
- **Response**:
  ```json
  {
    "status": "success",
    "data": [{UserDto}, ...]
  }
  ```