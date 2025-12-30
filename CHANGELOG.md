# Changelog

All notable changes to Project_ServletCookiesAuth will be documented in this file.

## [1.0.0] - 2024

### Added
- Initial project implementation
- Login page (login.html) with username/password form
- LoginServlet for authentication and cookie creation
- LogoutServlet for cookie destruction
- Cookie-based session tracking mechanism
- POST method for secure form submission
- Welcome message display on successful login
- Logout button with cookie destruction
- web.xml deployment descriptor
- Maven pom.xml for dependency management
- Complete documentation (README.md, USAGE.md)

### Technical Details
- Java Servlet 4.0 specification
- Cookie class for session management
- HttpServletRequest.getCookies() for retrieval
- HttpServletResponse.addCookie() for storage
- Cookie.setMaxAge(0) for destruction
- Form POST method for parameter hiding

### Course Lectures
- Lecture 32: Servlets Cookies login logout Part 1
- Lecture 33: Servlets Cookies login logout Part 2
- Lecture 34: Servlets Cookies login logout Part 3
