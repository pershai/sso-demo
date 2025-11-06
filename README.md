# SSO Demo with Spring Boot and Keycloak

This is a Spring Boot application demonstrating Single Sign-On (SSO) integration with Keycloak. The application showcases how to secure REST endpoints using JWT tokens issued by Keycloak.

## Prerequisites

- Java 17 or later
- Maven 3.6.3 or later
- Docker and Docker Compose (for running Keycloak locally)
- Keycloak server (can be run via Docker)

## Getting Started

### 1. Clone the Repository

```bash
git clone https://github.com/yourusername/sso-demo.git
cd sso-demo
```

### 2. Run Keycloak with Docker

1. Start Docker Desktop
2. Run the following command to start Keycloak:

```bash
docker-compose up -d
```

This will start Keycloak on port 9090.

### 3. Configure Keycloak

1. Access the Keycloak Admin Console at: http://localhost:9090
2. Log in with username `admin` and password `admin`
3. Create a new realm:
   - Click on the dropdown in the top-left corner
   - Select "Create Realm"
   - Name it "sso-demo-realm" and click "Create"

4. Create a client:
   - Go to "Clients" > "Create"
   - Client ID: `sso-demo-client`
   - Client Protocol: `openid-connect`
   - Root URL: `http://localhost:8080`
   - Click "Save"

5. Configure the client:
   - Set "Access Type" to `confidential`
   - Set "Valid Redirect URIs" to `http://localhost:8080/*`
   - Set "Web Origins" to `*` (for development only)
   - Click "Save"
   - Go to the "Credentials" tab and copy the "Secret" value

6. Create roles:
   - Go to "Realm Roles" > "Create Role"
   - Create roles: `ROLE_USER` and `ROLE_ADMIN`

7. Create users:
   - Go to "Users" > "Add user"
   - Create users (e.g., `user1`, `admin1`)
   - Set passwords in the "Credentials" tab (turn off "Temporary")
   - Assign roles in the "Role Mappings" tab

### 4. Configure the Application

1. Create a `.env` file in the project root with your Keycloak client secret:

```env
SSO_DEMO_CLIENT_SECRET=your-client-secret-from-keycloak
```

2. The application is configured to use the following Keycloak settings by default:
   - Realm: `sso-demo-realm`
   - Client ID: `sso-demo-client`
   - Auth Server URL: `http://localhost:9090`

   These can be modified in `application.properties` if needed.

### 5. Build and Run the Application

```bash
mvn clean install
mvn spring-boot:run
```

The application will start on `http://localhost:8080`.

## API Endpoints

- `GET /api/public` - Public endpoint (no authentication required)
- `GET /api/user` - Requires ROLE_USER or ROLE_ADMIN
- `GET /api/admin` - Requires ROLE_ADMIN

## Getting an Access Token

To access protected endpoints, you'll need to obtain a JWT token from Keycloak:

```bash
curl -X POST 'http://localhost:9090/realms/sso-demo-realm/protocol/openid-connect/token' \
  --header 'Content-Type: application/x-www-form-urlencoded' \
  --data-urlencode 'client_id=sso-demo-client' \
  --data-urlencode 'client_secret=your-client-secret' \
  --data-urlencode 'username=your-username' \
  --data-urlencode 'password=your-password' \
  --data-urlencode 'grant_type=password'
```

## Using the Access Token

Include the access token in the `Authorization` header of your requests:

```
Authorization: Bearer <your-access-token>
```

## Environment Variables

| Variable | Description | Default |
|----------|-------------|---------|
| `SSO_DEMO_CLIENT_SECRET` | Keycloak client secret | - |
| `SERVER_PORT` | Application port | 8080 |

## Troubleshooting

- **401 Unauthorized**: Make sure your token is valid and not expired
- **403 Forbidden**: Check if your user has the required roles
- **Keycloak connection issues**: Verify Keycloak is running and the realm/client are properly configured

## License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.
