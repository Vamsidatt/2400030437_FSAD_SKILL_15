package ccom.portal.app.controller;

import ccom.portal.app.entity.User;
import ccom.portal.app.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class PortalController {

    @Autowired
    private JwtUtil jwtUtil;

    /**
     * Task 2: Generate a JWT token upon login.
     * In Postman, send a POST request with a JSON body:
     * { "username": "vamsi", "password": "123", "role": "ADMIN" }
     */
    @PostMapping("/login")
    public String login(@RequestBody User user) {
        // For this task, we assume credentials are valid and generate a token
        // based on the role provided in the request body.
        return jwtUtil.generateToken(user.getUsername(), user.getRole());
    }

    /**
     * Task 4a: Admin-only endpoint to add records.
     */
    @GetMapping("/admin/add")
    public String addEmployee() {
        return "Success: Admin has added a new employee record.";
    }

    /**
     * Task 4b: Admin-only endpoint to delete records.
     */
    @DeleteMapping("/admin/delete")
    public String deleteEmployee() {
        return "Success: Admin has deleted the employee record.";
    }

    /**
     * Task 4c: Employee endpoint to view profile data.
     */
    @GetMapping("/employee/profile")
    public String viewProfile() {
        return "Success: Displaying employee profile-related data.";
    }
}