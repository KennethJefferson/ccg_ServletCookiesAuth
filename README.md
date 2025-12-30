# Project_ServletCookiesAuth

A session tracking application using HTTP Cookies for login/logout functionality in Java Servlets.

## Project Overview

This project demonstrates cookie-based session management in Java Servlets, including:
- Cookie creation and storage
- Cookie retrieval from requests
- Cookie destruction (logout)
- Form-based authentication

## Features

- **Login Page**: HTML form for username/password input
- **Cookie Creation**: Session cookies created on successful login
- **Session Tracking**: Cookies maintain user session across requests
- **Logout**: Cookie destruction using `setMaxAge(0)`
- **POST Method**: Secure form submission hiding parameters

## Project Structure

```
Project_ServletCookiesAuth/
├── src/
│   └── main/
│       ├── java/
│       │   └── com/
│       │       └── tutorial/
│       │           └── servlet/
│       │               ├── LoginServlet.java
│       │               └── LogoutServlet.java
│       └── webapp/
│           ├── WEB-INF/
│           │   └── web.xml
│           └── login.html
├── pom.xml
├── README.md
├── USAGE.md
└── CHANGELOG.md
```

## Prerequisites

- Java JDK 8 or higher
- Apache Tomcat 9.x or higher
- Maven 3.x (for building)
- IDE with Servlet support (Eclipse, IntelliJ, etc.)

## Installation

### Using Maven

1. Clone or copy the project to your workspace
2. Build with Maven:
   ```bash
   mvn clean package
   ```
3. Deploy the generated WAR file to Tomcat

### Using Eclipse

1. Import as a Dynamic Web Project
2. Add to Tomcat server
3. Run on server

## Default Credentials

- **Username**: admin
- **Password**: admin

## How It Works

### Cookie Lifecycle

1. **Creation**: When user logs in successfully, a cookie is created:
   ```java
   Cookie cook = new Cookie("user", userId);
   response.addCookie(cook);
   ```

2. **Retrieval**: Cookies are retrieved from requests:
   ```java
   Cookie[] cookies = request.getCookies();
   ```

3. **Destruction**: Cookies are destroyed by setting max age to 0:
   ```java
   cookie.setMaxAge(0);
   ```

### Cookie Age Settings

| Value | Duration |
|-------|----------|
| `0` | Destroyed immediately |
| `30` | 30 seconds |
| `30 * 60` | 30 minutes |
| `24 * 60 * 60` | 24 hours |
| `-1` | Stays forever (session cookie) |

## Technology Stack

- Java Servlets 4.0
- HTTP Cookies
- HTML5
- Apache Tomcat 9.x

## Key Concepts Demonstrated

1. **Cookie Class**: Creating cookies with name-value pairs
2. **HttpServletResponse.addCookie()**: Adding cookies to response
3. **HttpServletRequest.getCookies()**: Retrieving cookies from request
4. **Cookie.setMaxAge()**: Setting cookie expiration
5. **POST vs GET**: Using POST for secure form submission

## Course Reference

This project is from the **Java Servlets Tutorial** course:
- Lecture 32: Servlets Cookies login logout Part 1
- Lecture 33: Servlets Cookies login logout Part 2
- Lecture 34: Servlets Cookies login logout Part 3

## License

Educational project for learning purposes.
