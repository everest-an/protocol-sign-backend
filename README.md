# Protocol Sign - Backend API

## Overview

Protocol Sign Backend is a Spring Boot-based RESTful API service that provides blockchain-based digital signature functionality. It supports document management, signature creation, verification, and smart contract integration.

## Tech Stack

- **Framework**: Spring Boot 2.x
- **Language**: Java 8+
- **Build Tool**: Maven
- **Database**: MySQL (recommended) / PostgreSQL
- **Blockchain**: Ethereum (Web3j integration)
- **Authentication**: JWT Token
- **Email**: JavaMail API

## Project Structure

```
protocolsign-api/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── dsign/
│   │   │           ├── controller/     # REST API Controllers
│   │   │           ├── service/        # Business Logic Services
│   │   │           ├── entity/         # Database Entities (tbl_account, tbl_contract, tbl_email_service, tbl_pay_history)
│   │   │           ├── repository/     # Data Access Layer
│   │   │           ├── config/         # Configuration Classes
│   │   │           └── util/           # Utility Classes
│   │   └── resources/
│   │       ├── application.yml         # Application Configuration (TO BE CREATED)
│   │       └── static/                 # Static Resources
│   └── test/                           # Unit Tests
├── pom.xml                             # Maven Dependencies
└── README.md                           # This File
```

## Database Schema

The application uses the following main tables:

- **tbl_account**: User account information
- **tbl_contract**: Contract/document records with multiple status states
- **tbl_email_service**: Email verification code management
- **tbl_pay_history**: International payment records (e.g., Stripe)

## Key Features

### 1. User Management
- Email-based registration and login with verification codes
- MetaMask wallet integration
- JWT token authentication
- User profile management

### 2. Document/Contract Management
- PDF document upload and storage
- Contract status management (draft, pending, signed, completed, etc.)
- Document metadata management
- Multi-party document sharing

### 3. Digital Signature
- Electronic signature placement on documents
- Blockchain-based signature verification
- Signature timestamp recording
- Multi-signature support

### 4. Payment Integration
- Stripe payment integration
- Payment history tracking
- Subscription management

### 5. Smart Contract Integration
- Ethereum smart contract deployment
- Signature hash storage on blockchain
- Contract event listening
- Transaction verification

## API Endpoints

### Authentication
- `POST /api/auth/send-code` - Send email verification code
- `POST /api/auth/login` - User login (email + code)
- `POST /api/auth/wallet-login` - MetaMask wallet login
- `GET /api/auth/user-info` - Get current user information

### Document/Contract Management
- `POST /api/contract/upload` - Upload contract document
- `GET /api/contract/list` - Get user contracts
- `GET /api/contract/{id}` - Get contract details
- `PUT /api/contract/{id}/status` - Update contract status
- `DELETE /api/contract/{id}` - Delete contract

### Signature
- `POST /api/signature/create` - Create signature request
- `POST /api/signature/sign` - Sign document
- `GET /api/signature/verify/{id}` - Verify signature
- `GET /api/signature/history` - Get signature history

### Payment
- `POST /api/payment/create-intent` - Create Stripe payment intent
- `POST /api/payment/confirm` - Confirm payment
- `GET /api/payment/history` - Get payment history

## Configuration

### Required Environment Variables

Create `src/main/resources/application.yml`:

```yaml
server:
  port: 8080

spring:
  datasource:
    url: jdbc:mysql://localhost:3306/protocol_sign?useSSL=false&serverTimezone=UTC
    username: ${DB_USERNAME}
    password: ${DB_PASSWORD}
    driver-class-name: com.mysql.cj.jdbc.Driver
  
  jpa:
    hibernate:
      ddl-auto: update
    show-sql: true
    properties:
      hibernate:
        dialect: org.hibernate.dialect.MySQL8Dialect

  mail:
    host: smtp.gmail.com
    port: 587
    username: ${EMAIL_USERNAME}
    password: ${EMAIL_PASSWORD}
    properties:
      mail:
        smtp:
          auth: true
          starttls:
            enable: true

# JWT Configuration
jwt:
  secret: ${JWT_SECRET}
  expiration: 86400000  # 24 hours

# Ethereum Configuration
ethereum:
  node-url: ${ETH_NODE_URL}
  contract-address: ${CONTRACT_ADDRESS}
  private-key: ${PRIVATE_KEY}

# Stripe Configuration
stripe:
  api-key: ${STRIPE_API_KEY}
  webhook-secret: ${STRIPE_WEBHOOK_SECRET}

# File Upload Configuration
file:
  upload-dir: ./uploads
  max-size: 10485760  # 10MB
```

### Environment Variables

- `DB_USERNAME`: Database username
- `DB_PASSWORD`: Database password
- `EMAIL_USERNAME`: SMTP email address
- `EMAIL_PASSWORD`: SMTP email app password
- `JWT_SECRET`: JWT secret key (generate random 256-bit string)
- `ETH_NODE_URL`: Ethereum node URL (e.g., https://mainnet.infura.io/v3/YOUR_KEY)
- `CONTRACT_ADDRESS`: Deployed smart contract address
- `PRIVATE_KEY`: Ethereum private key (DO NOT COMMIT TO GIT)
- `STRIPE_API_KEY`: Stripe secret API key
- `STRIPE_WEBHOOK_SECRET`: Stripe webhook signing secret

## Build and Run

### Prerequisites
- Java 8 or higher
- Maven 3.6+
- MySQL 8.0+ or PostgreSQL 12+

### Local Development

```bash
# Clone the repository
git clone https://github.com/everest-an/protocol-sign-backend.git
cd protocol-sign-backend

# Create application.yml configuration
# Copy the template above and fill in your values

# Build the project
mvn clean install

# Run the application
mvn spring-boot:run
```

API will be available at `http://localhost:8080`

### Production Build

```bash
# Build JAR file
mvn clean package -DskipTests

# Run the JAR
java -jar target/protocolsign-api-1.0.0.jar
```

## Deployment

### Railway (Recommended for Startups)

1. Push code to GitHub
2. Connect Railway to your GitHub repository
3. Set environment variables in Railway dashboard
4. Deploy automatically

### Docker

```dockerfile
FROM openjdk:8-jdk-alpine
VOLUME /tmp
COPY target/protocolsign-api-1.0.0.jar app.jar
ENTRYPOINT ["java","-jar","/app.jar"]
```

```bash
docker build -t protocol-sign-backend .
docker run -p 8080:8080 protocol-sign-backend
```

## Testing

```bash
# Run unit tests
mvn test

# Run integration tests
mvn verify
```

## User Information Retrieval

The application provides utility methods to get current logged-in user information:

```java
// Get backend admin user information
CompanyUserAccountVO companyUserAccountVO = companyUserAccountService.selectCompanyToken();

// Get customer/end-user information
CustomerVO customerVO = customerService.selectCustomerToken();
```

## Security Best Practices

1. **Never commit sensitive data** to Git (use .gitignore)
2. Use environment variables for all secrets
3. Enable HTTPS in production
4. Implement rate limiting
5. Validate all inputs
6. Use parameterized queries
7. Keep dependencies updated

## Troubleshooting

### Database Connection Issues
- Verify database is running
- Check credentials in application.yml
- Ensure correct JDBC URL format

### Email Sending Issues
- Use Gmail App Password (not regular password)
- Enable 2FA and generate app-specific password
- Check SMTP settings

### Blockchain Issues
- Verify Ethereum node URL is accessible
- Check contract address is correct
- Ensure sufficient ETH for gas fees

## Contributing

1. Fork the repository
2. Create feature branch (`git checkout -b feature/name`)
3. Commit changes with clear messages
4. Push to branch
5. Create Pull Request

## License

Proprietary. All rights reserved.

## Contact

- Website: https://protocolsign.net
- Email: support@protocolsign.net

## Related Repositories

- Frontend: [protocol-sign-frontend](https://github.com/everest-an/protocol-sign-frontend)

---

**Version**: 1.0.0  
**Last Updated**: November 2025
