# CLAUDE.md - Project_ServletCookiesAuth

## Project Overview

This is a beginner-level Java Servlet project demonstrating cookie-based session tracking for login/logout functionality.

## Quick Commands

```bash
# Build with Maven
mvn clean package

# Run with embedded Tomcat
mvn tomcat7:run

# Access at
http://localhost:8080/Project_ServletCookiesAuth/login.html
```

## Project Structure

```
Project_ServletCookiesAuth/
├── src/main/java/com/tutorial/servlet/
│   ├── LoginServlet.java    # Handles authentication, creates cookie
│   └── LogoutServlet.java   # Destroys cookie, logs out user
├── src/main/webapp/
│   ├── login.html           # Login form (POST to /LoginServlet)
│   └── WEB-INF/web.xml      # Deployment descriptor
└── pom.xml                  # Maven build configuration
```

## Key Concepts

### Cookie Operations

1. **Create**: `new Cookie("name", "value")`
2. **Add to response**: `response.addCookie(cookie)`
3. **Retrieve from request**: `request.getCookies()` returns `Cookie[]`
4. **Destroy**: `cookie.setMaxAge(0)` then `response.addCookie(cookie)`

### Servlet Mappings

- `/LoginServlet` - Handles POST from login form
- `/LogoutServlet` - Handles GET for logout action

## Default Credentials

- **Username**: admin
- **Password**: admin

## When Modifying

1. Credentials are hardcoded in `LoginServlet.java` lines 61-62
2. Cookie name is "user" - used in both servlets
3. Form action URLs match `@WebServlet` annotations

## Dependencies

- Java Servlet API 4.0.1 (provided by Tomcat)
- Java 8+
- Apache Tomcat 9.x
