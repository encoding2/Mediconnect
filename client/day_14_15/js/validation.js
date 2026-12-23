function login() {
 
    var username = document.getElementById("loginUsername").value;
    var password = document.getElementById("loginPassword").value;
 
    // Validate empty fields
    if (username.trim() === "" || password.trim() === "") {
        if (typeof alert === "function") {
            alert("All fields are required");
        }
        return false;
    }
 
    console.log("Login clicked. Username: " + username + ", Password: " + password);
 
    return true;
}
 
function register() {
 
    var name = document.getElementById("registerName").value;
    var email = document.getElementById("registerEmail").value;
    var username = document.getElementById("registerUsername").value;
    var password = document.getElementById("registerPassword").value;
 
    // Frontend validation for registration form
    if (name.trim() === "" || email.trim() === "" ||
        username.trim() === "" || password.trim() === "") {
 
        if (typeof alert === "function") {
            alert("All fields are required");
        }
        return false;
    }
 
    // Validate email format
    var emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
 
    if (!emailRegex.test(email)) {
        if (typeof alert === "function") {
            alert("Please enter a valid email address");
        }
        return false;
    }
 
    // Validate username (no special characters)
    var usernameRegex = /^[a-zA-Z0-9]+$/;
 
    if (!usernameRegex.test(username)) {
        if (typeof alert === "function") {
            alert("Username should not contain special characters");
        }
        return false;
    }
 
    // Validate password
    // At least 8 characters, one uppercase letter and one number
    var passwordRegex = /^(?=.*[A-Z])(?=.*[0-9]).{8,}$/;
 
    if (!passwordRegex.test(password)) {
        if (typeof alert === "function") {
            alert("Password must contain at least 8 characters, one uppercase letter and one number");
        }
        return false;
    }
 
    console.log("Register clicked. Name: " + name +
                ", Email: " + email +
                ", Username: " + username +
                ", Password: " + password);
 
    return true;
}
 
if (typeof module !== "undefined") {
    module.exports = { login, register };
}
