<?php
// Include the database connection file (db.php)
// This file connects PHP to MySQL database
include 'db.php';

// Get form data sent using POST method
// 'name', 'email', 'password' are input field names from the form
$name = $_POST['name'];
$email = $_POST['email'];
$password = $_POST['password'];

// SQL query to insert data into 'students' table
// '?' are placeholders to safely insert values
$sql = "INSERT INTO students (name, email, password) VALUES (?, ?, ?)";

// Prepare the SQL statement
// This makes the query ready to execute securely
$stmt = $conn->prepare($sql);

// Bind the actual values to the placeholders
// "sss" means all three values are strings (name, email, password)
$stmt->bind_param("sss", $name, $email, $password);

// Execute the query (insert data into database)
if ($stmt->execute()) {
    // If insertion is successful
    echo "Registration successful!";
} else {
    // If there is an error, show error message
    echo "Error: " . $stmt->error;
}

// Close the database connection
$conn->close();
?>