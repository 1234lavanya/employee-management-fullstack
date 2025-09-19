<!DOCTYPE html>
<html>
<head>
    <title>User Registration</title>
    <!-- Bootstrap CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body {
            background-color: #f8f9fa;
            display: flex;
            justify-content: center;
            align-items: center;
            height: 100vh;
        }
        .card {
            width: 400px;
            padding: 20px;
        }
    </style>
</head>
<body>
    <div class="card shadow">
        <h3 class="text-center mb-4">User Registration</h3>
        <form id="registerForm">
            <div class="mb-3">
                <input type="text" name="userName" class="form-control" placeholder="Name" required>
            </div>
            <div class="mb-3">
                <input type="email" name="userEmail" class="form-control" placeholder="Email" required>
            </div>
            <div class="mb-3">
                <input type="text" name="userPhone" class="form-control" placeholder="Mobile" required>
            </div>
            <div class="mb-3">
                <select name="role" class="form-select" required>
                    <option value="">Select Role</option>
                    <option value="ADMIN">ADMIN</option>
                    <option value="USER">USER</option>
                </select>
            </div>
            <div class="mb-3">
                <input type="password" name="userPassword" class="form-control" placeholder="Password" required>
            </div>
            <button type="submit" class="btn btn-primary w-100">Register</button>
            <p class="text-center mt-2">Already have an account? <a href="login.php">Login</a></p>
        </form>
    </div>

    <script>
        document.getElementById("registerForm").addEventListener("submit", async function(e) {
            e.preventDefault();

            const formData = {
                userName: this.userName.value,
                userEmail: this.userEmail.value,
                userPhone: this.userPhone.value,
                role: this.role.value,
                userPassword: this.userPassword.value
            };

            try {
                const res = await fetch("http://localhost:8081/UserRegistration/Creation/RegisterUser", {
                    method: "POST",
                    headers: { "Content-Type": "application/json" },
                    body: JSON.stringify(formData)
                });

                const data = await res.json();

                if (data.statusCode === "SUCCESS") {
                    alert(" " + data.statusdescription);
                    window.location.href = "login.php";
                } else {
                    alert("⚠️ " + data.statusdescription);
                }
            } catch (error) {
                alert(" Error: " + error.message);
            }
        });
    </script>
</body>
</html>
