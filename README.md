# Customer Account Management API

A RESTful API developed using Java 8 and Spring Boot 2.6.15 for creating and retrieving customer account information.

### Technologies Used

* Java 8
* Spring Boot 2.6.15
* Spring Data JPA
* H2 In-Memory Database 
* Maven 
* Lombok

### Features

* Create customer accounts
* Retrieve customer account information
* Support Savings and Checking account types
* Validate required customer information
* Validate email format and field lengths
* Handle invalid requests and missing customer records

### API Endpoints

#### 1. Create Customer Account 
##### Method: `POST`
##### Endpoint: `/api/v1/account`
##### Sample Request Body:
`{
"customerName": "Test Customer",
"customerMobile": "09081234567",
"customerEmail": "test@example.com",
"address1": "Test Address",
"address2": "Unit 2",
"accountType": "S"
}`

_Account types:
S – Savings
C – Checking_

##### Success Response: 201 Created
`{
"customerNumber": 2,
"transactionStatusCode": 201,
"transactionStatusDescription": "Customer account created"
}`

#### 2. Retrieve Customer Account
##### Method: `GET`
##### Endpoint: ` /api/v1/account/{customerNumber}`
##### Sample Path : `/api/v1/account/2`

##### Success Response: 201 Created
`{
  "customerNumber": 2,
  "customerName": "Test Customer",
  "customerMobile": "09081234567",
  "customerEmail": "test@example.com",
  "address1": "Test Address",
  "address2": "Unit 2",
  "savings": [
    {
      "accountNumber": 2,
      "accountType": "Savings",
      "availableBalance": 0.00
    }
  ],
  "transactionStatusCode": 302,
  "transactionStatusDescription": "Customer Account found"
}`

### How to Run
1. Clone the repository:
   `git clone https://github.com/kohyooo/customer-service.git`
2. Navigate to the project directory:
   `cd customer-service`
3. Run the application using Maven Wrapper.
   * Windows: `mvnw.cmd spring-boot:run`
   * Linux/macOS:: `./mvnw spring-boot:run`
4. Access the application at: http://localhost:8080

### Database

The application uses an H2 in-memory database with Spring Data JPA for database operations. Data is stored during application runtime.