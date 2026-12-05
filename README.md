# Coffee Shop Application

<p align="center">
  <img src="./images/logo.png" alt="Coffee Shop Application logo" width="180">
</p>

Coffee Shop Application is a full-stack coffee ordering and membership prototype consisting of a native Android client and a Flask REST API with PostgreSQL persistence. The Android app provides branded welcome, registration, and login screens, and can submit account registration details to the backend.

The project also includes a mobile-first visual design system and reference design assets for a future menu, cart, checkout, loyalty, and order-tracking experience.

## Table of Contents

- [Features](#features)
- [Tech Stack](#tech-stack)
- [Project Structure](#project-structure)
- [Requirements](#requirements)
- [Database Setup](#database-setup)
- [Backend Setup](#backend-setup)
- [Android Setup](#android-setup)
- [API Reference](#api-reference)
- [Design Assets](#design-assets)
- [Testing](#testing)
- [Security and Configuration Notes](#security-and-configuration-notes)
- [Development Status](#development-status)
- [Troubleshooting](#troubleshooting)
- [Contributing](#contributing)

## Features

### Implemented

- Coffee-themed Android welcome screen
- Account registration screen with full name, email, and password fields
- Client-side required-field validation
- Retrofit integration for REST API calls
- Loading-state and error handling during registration
- Flask authentication API with JSON responses
- PostgreSQL-backed user lookup and account insertion
- Password hashing with bcrypt
- JWT generation for successful login
- CORS support and request logging
- JSON 404 responses for unknown API routes
- Edge-to-edge layouts and password visibility controls

### In Progress / Planned

- Complete login submission and session storage in the Android app
- Coffee menu and category browsing
- Drink customization
- Cart and checkout
- Cafe pickup and order tracking
- Loyalty/rewards membership
- Automated backend tests and database migrations
- HTTPS and environment-specific Android API configuration

## Tech Stack

### Android

- Kotlin
- Android SDK 24+
- Android Gradle Plugin
- Material Components
- ConstraintLayout
- Retrofit 3
- Gson converter
- Coroutines and lifecycle Kotlin extensions

### Backend

- Python 3
- Flask
- Flask-CORS
- PyJWT
- bcrypt
- psycopg2
- python-dotenv

### Database

- PostgreSQL

## Project Structure

```text
coffeShopApp/
├── backend/
│   ├── app.py                         # Flask application entry point
│   ├── .env                           # Local backend environment variables
│   ├── database/
│   │   ├── connect.py                 # PostgreSQL connection and shared db instance
│   │   └── auth/
│   │       ├── login/loginDb.py       # Login database operations
│   │       └── register/registerDb.py # Registration database operations
│   ├── routes/auth/
│   │   ├── authRoute.py               # Authentication blueprint
│   │   ├── loginRoute/loginRoute.py   # Login endpoint
│   │   └── registerRoute/registerRoute.py
│   ├── logFormatter/                  # Console log formatting
│   └── logs/requests.log              # HTTP request log
├── coffeshop/
│   ├── app/src/main/
│   │   ├── java/com/example/coffeshop/
│   │   │   ├── MainActivity.kt
│   │   │   ├── RegisterActivity.kt
│   │   │   ├── LoginActivity.kt
│   │   │   └── requests/RegisterRequest.kt
│   │   ├── res/layout/                # Welcome, register, and login layouts
│   │   ├── res/drawable/              # App artwork
│   │   └── AndroidManifest.xml
│   ├── build.gradle.kts
│   └── gradle/libs.versions.toml
├── coffee design/                     # HTML and design reference assets
├── testcode/createuser.py             # PostgreSQL table setup helper
├── images/logo.png
└── docs/todo.md
```

## Requirements

Before starting, install:

- Android Studio with an Android SDK for API level 37
- JDK 17 or newer
- Python 3.10 or newer
- PostgreSQL
- An Android emulator or a physical Android device on the same network as the backend

The Gradle wrapper downloads Gradle automatically.

## Database Setup

1. Start PostgreSQL.
2. Create or select a database.
3. Create the required table:

```sql
CREATE TABLE IF NOT EXISTS coffeeUsers (
    id INT PRIMARY KEY GENERATED ALWAYS AS IDENTITY,
    fullname TEXT NOT NULL,
    email TEXT UNIQUE NOT NULL,
    password TEXT NOT NULL,
    created_at TEXT NOT NULL
);
```

The repository also contains a small setup script at [`testcode/createuser.py`](./testcode/createuser.py). It creates the same table with PostgreSQL's `psycopg2` package.

> [!NOTE]
> Use unique, development-only credentials. Password hashes may be adapted by PostgreSQL differently depending on the table's actual password column type. For new deployments, bytea is a suitable type for raw bcrypt bytes, or the application should consistently store an encoded string.

## Backend Setup

From the repository root:

```bash
cd backend
python3 -m venv .venv
source .venv/bin/activate
pip install flask flask-cors PyJWT bcrypt psycopg2-binary python-dotenv
```

Create `backend/.env` (this file is intentionally ignored by Git):

```dotenv
dataBaseHost=localhost
dataBasePort=5432
dataBaseName=postgres
dataBasePassword=your_postgresql_password
secretKey=replace_with_a_long_random_secret
```

Generate a strong JWT secret with a command such as:

```bash
python3 -c "import secrets; print(secrets.token_hex(32))"
```

Start the Flask server:

```bash
cd backend
python3 app.py
```

The API listens on `0.0.0.0:3001` and is available at:

```text
http://localhost:3001
```

Request and application logs are written to both the console and [`backend/logs/requests.log`](./backend/logs/requests.log).

## Android Setup

1. Open the [`coffeshop/`](./coffeshop) directory in Android Studio.
2. Allow Gradle to synchronize and download dependencies.
3. Confirm `compileSdk 37` and `minSdk 24` are available.
4. Update the API base URL in [`RegisterRequest.kt`](./coffeshop/app/src/main/java/com/example/coffeshop/requests/RegisterRequest.kt):

```kotlin
private const val baseUrl = "http://YOUR_HOST_IP:3001"
```

- Use `10.0.2.2:3001` for an Android emulator reaching a backend on the host machine.
- Use the computer's LAN IP for a physical device.
- Do not use `localhost` as the API address on a device or emulator unless it refers to the device itself.

The backend must be reachable from the selected device, and the current network security configuration permits cleartext HTTP traffic.

Build or run from Android Studio, or use the Gradle wrapper:

```bash
cd coffeshop
./gradlew assembleDebug
```

The debug APK is generated at:

```text
coffeshop/app/build/outputs/apk/debug/app-debug.apk
```

Run unit tests and instrumentation tests with:

```bash
cd coffeshop
./gradlew test
./gradlew connectedAndroidTest
```

`connectedAndroidTest` requires a running emulator or USB-connected device.

## API Reference

All API routes are under the `/auth` blueprint.

### Register

```http
POST /auth/register/
Content-Type: application/json
```

Request:

```json
{
  "fullname": "Jane Doe",
  "email": "jane@example.com",
  "password": "a-strong-password"
}
```

Success:

```json
{
  "status": "success",
  "message": "User data registered on the database",
  "statusCode": 200
}
```

The Android registration request is sent to this endpoint through Retrofit.

### Login

```http
POST /auth/login/
Content-Type: application/json
```

Request:

```json
{
  "email": "jane@example.com",
  "password": "a-strong-password"
}
```

The endpoint verifies the bcrypt password and, on success, returns a JWT with a 31-day expiry.

```json
{
  "status": "success",
  "message": "User logged in successfully",
  "token": "<jwt>",
  "statusCode": 200
}
```

### General Responses

- `400`: Missing required fields
- `401`: Invalid email or password
- `404`: Unknown route or missing registration user data
- `500`: Server or database error

The login route currently exists in the backend, but the Android login screen does not yet submit credentials.

## Design Assets

- [`coffee design/`](./coffee%20design) contains a dashboard mockup, cart/checkout reference, and HTML design exports.
- [`coffee design/roast_ritual/DESIGN.md`](./coffee%20design/roast_ritual/DESIGN.md) documents the Roast & Ritual color, typography, spacing, elevation, shape, and component system.
- [`images/logo.png`](./images/logo.png) contains the project logo.
- [`coffeshop/app/src/main/res/drawable/coffeelogo.jpeg`](./coffeshop/app/src/main/res/drawable/coffeelogo.jpeg) is the Android app artwork.

The existing app uses the warm espresso, cream, caramel, and off-white palette described in the design references.

## Testing

Android unit test scaffold:

- `coffeshop/app/src/test/java/com/example/coffeshop/ExampleUnitTest.kt`

Android instrumentation test scaffold:

- `coffeshop/app/src/androidTest/java/com/example/coffeshop/ExampleInstrumentedTest.kt`

Backend tests are not yet included. Suggested coverage includes route validation, duplicate-email behavior, bcrypt verification, database availability failures, and JWT claims.

## Security and Configuration Notes

- Keep `backend/.env` private and never commit credentials or real JWT secrets.
- Replace development secrets before deploying.
- Use HTTPS and a non-cleartext API transport in production.
- Move the Android API URL to BuildConfig or a flavor/resource configuration instead of a hard-coded IP.
- Add server-side email format and password-strength validation.
- Prefer returning HTTP `409` for an existing account instead of the current `301`.
- Protect future authenticated routes and validate JWTs.
- Review and remove generated build, Gradle cache, bytecode, and log files from version control where appropriate.

## Development Status

The implemented end-to-end path is account registration:

1. Android registration activity validates required fields.
2. Retrofit sends JSON to Flask.
3. Flask checks for an existing email.
4. bcrypt hashes the password.
5. PostgreSQL inserts the user.

Login and the broader coffee-shopping experience are represented in layouts and design assets, but are not all wired into the backend or Android app yet.

## Troubleshooting

### Flask cannot connect to PostgreSQL

- Confirm PostgreSQL is running.
- Verify the host, port, database name, and password in `backend/.env`.
- Confirm that PostgreSQL allows connections from the Flask host.
- Review startup and database errors printed by `app.py`.

### Android cannot reach the API

- Confirm the Flask server is running on port `3001`.
- Update `baseUrl` to an address reachable from the Android emulator or device.
- Ensure the phone and backend computer are on the same network.
- Confirm that firewall settings permit TCP port `3001`.

### Emulator or device does not accept the HTTP URL

The project currently allows cleartext HTTP through `network_security_config.xml`. For production, configure HTTPS and remove cleartext traffic.

## Contributing

1. Create a feature branch.
2. Keep Android and backend API changes synchronized.
3. Document environment variables and database schema changes.
4. Run the Gradle unit tests and build the debug APK before submitting changes.
5. Do not commit secrets, local SDK paths, generated build output, or personal database credentials.
