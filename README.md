# E-Commerce Microservices

Microservices-based e-commerce backend for the Turing Academy assignment.

## Current services

- `ms-user`
- `ms-auth`

Additional services will be added to this repository as the project grows.

## Project structure

```text
.
├── ms-auth
├── ms-user
└── README.md
```

## Local configuration

Sensitive values are loaded from environment variables.

You can use [`.env.example`](/C:/Users/Libra/Desktop/Projects/TuringAcademy/.env.example) as a reference when configuring local run profiles in IntelliJ.

Each service currently expects its own run configuration. `ms-user` and `ms-auth` both read generic names like `DB_URL`, so set environment variables separately for each service rather than trying to share one global set.

### `ms-user`

```text
DB_URL=jdbc:mysql://localhost:3306/ms_user_db?useSSL=false&serverTimezone=UTC
DB_USERNAME=your_mysql_user
DB_PASSWORD=your_mysql_password
```

### `ms-auth`

```text
DB_URL=jdbc:mysql://localhost:3306/ms_auth_db?useSSL=false&serverTimezone=UTC
DB_USERNAME=your_mysql_user
DB_PASSWORD=your_mysql_password
JWT_SECRET_KEY=your-strong-jwt-secret-at-least-32-bytes-long
JWT_ACCESS_TOKEN_EXPIRATION=900000
JWT_REFRESH_TOKEN_EXPIRATION=604800000
MS_USER_URL=http://localhost:8080/api/ms-user/users
```

## Notes

- Do not commit real credentials.
- `ms-user` tests currently pass.
- `ms-auth` still needs controller and authentication flow implementation before it will build successfully.
