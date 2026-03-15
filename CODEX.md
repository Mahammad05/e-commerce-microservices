# CODEX.md

## Project

Repository name: `e-commerce-microservices`

This repository contains a microservices-based e-commerce backend for the Turing Academy assignment.

Current services:

- `ms-user`
- `ms-auth`

Planned services:

- `ms-account`
- `ms-inventory`
- `ms-order`
- `ms-payment`
- `ms-delivery`

## Assignment summary

The system should use:

- REST APIs for CRUD and normal service-to-service operations
- RabbitMQ only for the order workflow

Required order flow:

1. `ms-order` publishes `ORDER_CREATED`
2. `ms-inventory` consumes it and publishes `STOCK_UPDATED`
3. `ms-payment` consumes it and publishes `PAYMENT_SUCCESS` or `PAYMENT_FAILED`
4. `ms-order` confirms or cancels the order
5. `ms-delivery` consumes `ORDER_CONFIRMED`
6. `ms-delivery` publishes `DELIVERY_COMPLETED`
7. `ms-order` marks the order as delivered

## Important project decisions

- Use one Git repository for the whole system, not one repo per microservice.
- Keep services as subfolders in the root repository.
- Sensitive configuration must not be hardcoded in source files.
- Use environment variables for DB credentials, JWT secret, and service URLs.

## Current state

### ms-user

`ms-user` is currently the more stable service.

Implemented:

- create user
- get user by id
- get all users
- check user existence by email
- basic validation
- Swagger/OpenAPI dependency
- exception handling
- controller tests

Important changes already made:

- removed password from `ms-user` public DTOs
- removed password field from `ms-user` entity
- reduced sensitive logging in AOP
- moved DB config to environment-variable-based configuration

Known notes:

- API base path is currently `api/ms-user/users`
- assignment wording uses `/users`, so this is an intentional internal prefix for now

### ms-auth

`ms-auth` is incomplete.

Implemented:

- JWT service
- JWT authentication filter
- Spring Security configuration
- user repository/entity skeleton
- DTOs for register/login/auth response

Missing or incomplete:

- auth controller
- registration flow
- login flow
- refresh token flow
- proper exception handling
- tests beyond context loading

Current status:

- `ms-auth` does not build successfully yet because authentication service implementation is unfinished

## Architecture guidance

### Responsibility split

Preferred boundary:

- `ms-user` owns user profile data
- `ms-auth` owns credentials and JWT logic

That means:

- `ms-user` should not own password storage
- `ms-auth` should handle password hashing, login, and token issuing
- registration should be orchestrated by `ms-auth`, which creates the user in `ms-user` and stores auth credentials locally

## Configuration guidance

Both services currently use generic environment names like:

- `DB_URL`
- `DB_USERNAME`
- `DB_PASSWORD`

Because of that, run them with separate IntelliJ run configurations, each with its own environment variable values.

`ms-auth` also expects:

- `JWT_SECRET_KEY`
- `JWT_ACCESS_TOKEN_EXPIRATION`
- `JWT_REFRESH_TOKEN_EXPIRATION`
- `MS_USER_URL`

## Working conventions

- Prefer making changes directly instead of only describing them.
- Before editing, inspect the code first and understand current structure.
- Do not reintroduce hardcoded secrets into config files.
- Do not expose passwords in DTOs, logs, or API responses.
- Keep repository root clean: `.idea/`, `target/`, logs, and `.env` files should stay ignored.
- Prefer concise, pragmatic changes over overengineering.

## Next recommended tasks

1. Finish `ms-auth`
2. Add `AuthController` with:
   - `POST /auth/register`
   - `POST /auth/login`
   - optional refresh endpoint
3. Implement registration flow from `ms-auth` to `ms-user`
4. Store hashed credentials only in `ms-auth`
5. Add tests for auth success/failure flows
6. Add root-level docs and later Docker Compose when more services exist

## Useful reminder for future chats

If a new chat starts in only one service folder, assume this repository is still part of the same `e-commerce-microservices` system and preserve the architecture decisions above unless explicitly changed by the user.
