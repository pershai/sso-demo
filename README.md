# SSO Demo with Keycloak

## Overview
This project demonstrates a Single Sign-On (SSO) implementation using Keycloak as the identity provider. It consists of two main components:

1. **sso-demo-app**: Main application that handles user authentication via Keycloak
2. **token-server**: Separate service for token validation and user information retrieval

## Prerequisites

- Java 17 or higher
- Maven 3.6.3 or higher
- Keycloak server (version 22.0.1 recommended)
- Docker (optional, for running Keycloak via docker-compose)

## Keycloak Setup

1. **Start Keycloak**:
   ```bash
   docker-compose up -d
   ```

2. **Access Keycloak Admin Console**:
   - URL: http://localhost:8800/admin
   - Username: `admin`
   - Password: `admin`

3. **Create Realm**:
   - Click "Create Realm"
   - Name: `my-sso-demo-realm`

4. **Create Client for sso-demo-app**:
   - Go to Clients → Create
   - Client ID: `sso-demo-client`
   - Root URL: `http://localhost:8080`
   - Access Type: `confidential`
   - Valid Redirect URIs: `http://localhost:8080/*`
   - Web Origins: `http://localhost:8080`

5. **Get Client Secret**:
   - Go to Clients → `sso-demo-client` → Credentials
   - Copy the "Secret" value
   - Set it as an environment variable: `SSO_DEMO_CLIENT_SECRET`

## Running the Applications

### sso-demo-app
```bash
cd sso-demo-app
mvn spring-boot:run
```
Access: http://localhost:8080

### token-server
```bash
cd token-server
mvn spring-boot:run
```
Access: http://localhost:8081

## Environment Variables

### sso-demo-app
```properties
SSO_DEMO_CLIENT_SECRET=your-client-secret-from-keycloak
```

## API Endpoints

### Token Server (http://localhost:8081)
- `GET /api/tokens/validate` - Validate JWT token
- `GET /api/tokens/user-info` - Get user information from JWT

## Project Structure

```
sso-demo/
├── sso-demo-app/           # Main application
│   └── src/main/
│       └── java/com/softteco/ssodemo/
│           ├── controller/  # Web controllers
│           └── security/    # Security configurations
│
└── token-server/           # Token validation service
    └── src/main/
        └── java/com/example/tokenserver/
            ├── config/     # Security configurations
            └── controller/ # Token-related endpoints
```

## Troubleshooting

1. **Connection Issues**:
   - Verify Keycloak is running at http://localhost:8800
   - Check realm name and client ID in application properties

2. **Authentication Failures**:
   - Verify client secret is correctly set
   - Check user roles and permissions in Keycloak

3. **CORS Issues**:
   - Ensure allowed origins are correctly configured in both applications

## License

This project is licensed under the MIT License.