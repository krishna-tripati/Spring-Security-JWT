# Spring Security Demo – JWT Authentication <br>

# Overview <br>

This project demonstrates how to implement authentication and authorization using Spring Security and JWT (JSON Web Token) in a Spring Boot application. <br>

It includes user registration, secure password storage using BCrypt, JWT-based login, and role-based access control for USER and ADMIN roles.<br>

The main objective of this project is to understand how Spring Security works internally and how JWT authentication is implemented in a real-world backend application. <br> <br>
# Features <br>

User Registration <br>

Secure Password Hashing using BCrypt <br>

Spring Security Authentication <br>

JWT Token Generation and Validation <br>

Stateless Authentication <br>

Role-Based Authorization (USER and ADMIN) <br>

Custom UserDetails Implementation <br>

Custom UserDetailsService Implementation <br>

Protected REST APIs <br>

Access Control using hasRole() and @PreAuthorize <br> <br>

# Tech Stack <br>

Java, Spring Boot, Spring Security, Spring Data JPA, Hibernate,
MySQL,JWT, BCrypt Password Encoder, Maven, Postman <br> <br>

# Security Concepts Implemented <br>

# 1. UserDetails <br>

Implemented a custom CustomerUserDetails class to provide user information and authorities to Spring Security. <br>

# 2. UserDetailsService <br>

Implemented CustomerUserDetailsService to load user details from the database using the username. <br>

# 3. PasswordEncoder <br>

Used BCryptPasswordEncoder to securely hash passwords before storing them in the database. <br>

# 4. JWT Authentication <br>

Implemented JWT token generation and validation using a custom JwtService. <br>

Username is stored as the JWT subject. <br>

User role is stored as a JWT claim. <br>

Token expiration is configured for one hour. <br>

JWT signature is verified during token validation. <br>

# 5. JWT Authentication Filter <br>

Created a custom JwtAuthenticationFilter extending OncePerRequestFilter. <br>

It extracts the JWT from the Authorization header, validates the token, loads user details, and sets authentication in the SecurityContext. <br>

# 6. Role-Based Authorization <br>

Implemented role-based access control. <br> 

USER can access user-protected endpoints. <br>

ADMIN can access admin-protected endpoints. <br>

Unauthorized access to protected resources is denied. <br> <br>


# Authentication Flow <br>

User registers with a username and password. <br>

Password is encrypted using BCrypt. <br>

User logs in with valid credentials. <br>

Spring Security authenticates the user. <br>

JWT token is generated and returned. <br>

Client sends the token in the Authorization header. <br>

JWT filter validates the token. <br>

Spring Security checks the user's role. <br>
 
Access is granted or denied based on authorization rules. <br> <br>

# JWT Testing with Postman <br>

After successful login, the application returns a JWT token. <br>

For protected endpoints: <br>

Open Postman.<br>

Select the Authorization tab.<br>

Choose Bearer Token.<br>

Paste the generated JWT token.<br>

Send the request.<br>
