# Usage Guide - Project_ServletCookiesAuth

## Quick Start

1. Deploy the application to Tomcat
2. Navigate to `http://localhost:8080/Project_ServletCookiesAuth/login.html`
3. Enter credentials (admin/admin)
4. Click "Login" to authenticate
5. Click "Logout" to destroy the session cookie

## Application Flow

### Step 1: Access Login Page

Navigate to the login page:
```
http://localhost:8080/Project_ServletCookiesAuth/login.html
```

You'll see a form with:
- Username field (text input)
- Password field (password input)
- Login button

### Step 2: Login

Enter the credentials:
- **Username**: admin
- **Password**: admin

Click the "Login" button. The form submits via POST to `/LoginServlet`.

### Step 3: Successful Login

If credentials are correct:
- A cookie named "user" is created with your username
- Message displayed: "Welcome admin"
- A "Logout" button appears

### Step 4: Failed Login

If credentials are incorrect:
- Message displayed: "Invalid User"
- No cookie is created

### Step 5: Logout

Click the "Logout" button to:
- Destroy the session cookie (setMaxAge(0))
- Display message: "You have been successfully logged out"

## Code Examples

### Creating a Cookie

```java
// Create a new cookie with name "user" and value from login
Cookie cook = new Cookie("user", userId);

// Add the cookie to the response
response.addCookie(cook);
```

### Retrieving Cookies

```java
// Get all cookies from the request
Cookie[] cookies = request.getCookies();

// Access first cookie (index 0)
String value = cookies[0].getValue();
```

### Destroying a Cookie

```java
// Get cookies array
Cookie[] cookies = request.getCookies();

// Set max age to 0 to destroy immediately
cookies[0].setMaxAge(0);

// Add back to response to update client
response.addCookie(cookies[0]);
```

### Setting Cookie Duration

```java
// Cookie expires in 30 seconds
cookie.setMaxAge(30);

// Cookie expires in 30 minutes
cookie.setMaxAge(30 * 60);

// Cookie expires in 24 hours
cookie.setMaxAge(24 * 60 * 60);

// Session cookie (deleted when browser closes)
cookie.setMaxAge(-1);
```

## Testing Scenarios

### Scenario 1: Valid Login
1. Enter: admin / admin
2. Expected: "Welcome admin" + Logout button
3. Cookie created: user=admin

### Scenario 2: Invalid Username
1. Enter: wronguser / admin
2. Expected: "Invalid User"
3. No cookie created

### Scenario 3: Invalid Password
1. Enter: admin / wrongpassword
2. Expected: "Invalid User"
3. No cookie created

### Scenario 4: Logout
1. After successful login, click "Logout"
2. Expected: "You have been successfully logged out"
3. Cookie destroyed (maxAge=0)

## Browser Developer Tools

### Viewing Cookies (Chrome)

1. Right-click > Inspect
2. Go to Application tab
3. Expand Cookies in left sidebar
4. Select your localhost domain
5. View "user" cookie after login

### Cookie Properties

| Property | Value |
|----------|-------|
| Name | user |
| Value | admin (or username) |
| Domain | localhost |
| Path | / |
| Expires | Session or specified time |

## Servlet Mapping

### Using Annotations (Java EE 6+)

```java
@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
    // ...
}
```

### Using web.xml

```xml
<servlet>
    <servlet-name>LoginServlet</servlet-name>
    <servlet-class>com.tutorial.servlet.LoginServlet</servlet-class>
</servlet>
<servlet-mapping>
    <servlet-name>LoginServlet</servlet-name>
    <url-pattern>/LoginServlet</url-pattern>
</servlet-mapping>
```

## Common Issues

### Issue: Cookie Not Created
- Check that `response.addCookie(cook)` is called
- Ensure response is not committed before adding cookie

### Issue: Cookie Not Retrieved
- Ensure cookie was created in a previous request
- Check cookie path matches current request path

### Issue: Logout Not Working
- Must set `maxAge(0)` AND add cookie back to response
- Cookie name must match exactly

## Security Notes

- This is a basic demo; production apps should use HTTPS
- Passwords should be hashed, not hardcoded
- Consider HttpOnly and Secure cookie flags
- Use database validation in real applications
