# HN Tiket - Movie and Event Ticket Booking App

## Overview

HN Tiket is an Android application developed to provide a simple platform for browsing and booking movie and event tickets in Indonesia.

Users can explore available movies and events, view ticket details, register and log in using their phone numbers, and manage their purchased tickets through a personal profile.

The application uses SQLite for local data storage and Kotlin for Android development.

## Key Features

- **User Registration and Login:** Create an account and authenticate using a phone number and password.
- **Home Page:** Browse available movies and events.
- **Movie and Event Details:** View descriptions, images, and ticket prices.
- **Ticket Booking:** Book tickets by providing customer information and selecting a payment method.
- **User Profile:** View account information and previously purchased tickets.
- **Ticket Management:** View and delete stored ticket records.
- **Session Management:** Log out and clear the active user session.

## Technology Stack

- **Programming Language:** Kotlin
- **Database:** SQLite
- **UI Components:** Material Design
- **Android Libraries:** AndroidX, Material Components
- **Build System:** Gradle
- **Development Environment:** Android Studio

## Database Structure

The application uses two local SQLite databases:

| Database | Description |
|---|---|
| `users.db` | Stores user account information, including ID, full name, phone number, and password. |
| `tickets.db` | Stores ticket records, including ID, customer name, phone number, ticket title, and creation date. |

## Project Structure

```text
hn-tiket/
│
└── app/
    └── src/
        └── main/
            ├── java/com/example/hntiket/
            │   ├── Activities
            │   ├── Adapters
            │   ├── Database Helpers
            │   └── Models
            │
            ├── res/
            │   ├── layout/
            │   ├── drawable/
            │   └── values/
            │
            └── AndroidManifest.xml
```

## Installation and Setup

1. Clone this repository.
2. Open the project in Android Studio.
3. Sync the Gradle dependencies.
4. Build the application.
5. Run it on an Android emulator or physical device.

**Minimum Android SDK:** API 24 (Android 7.0).

## Usage

1. Open the application and navigate through the landing page.
2. Register a new account and log in.
3. Browse available movies and events.
4. Select an item to view its details.
5. Book a ticket by entering the required information and selecting a payment method.
6. View purchased tickets in the profile section.
7. Log out when finished.

## Contributors

- **Muhammad Habil Aswad**
- **Muhammad Nabil Maulana**

## Project Context

Developed as a university project to apply Android application development, local database management, and mobile user interface design.

## Notes

This application uses local SQLite databases. User and ticket data are stored on the device and are not synchronized with a remote server.
