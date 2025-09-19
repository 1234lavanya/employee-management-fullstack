<!DOCTYPE html>
<html>
<head>
    <title>User Login</title>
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
        <h3 class="text-center mb-4">User Login</h3>
        <form id="loginForm">
            <div class="mb-3">
                <input type="email" name="userEmail" class="form-control" placeholder="Email" required>
            </div>
            <div class="mb-3">
                <input type="password" name="userPassword" class="form-control" placeholder="Password" required>
            </div>
            <button type="submit" class="btn btn-primary w-100">Login</button>
            <p class="text-center mt-2">Don't have an account? <a href="register.php">Register</a></p>
        </form>
    </div>

    <script>
        document.getElementById("loginForm").addEventListener("submit", async function(e) {
            e.preventDefault();

            const formData = {
                userEmail: this.userEmail.value,
                userPassword: this.userPassword.value
            };

            try {
                const res = await fetch("http://localhost:8081/UserRegistration/Creation/login", {
                    method: "POST",
                    headers: { "Content-Type": "application/json" },
                    body: JSON.stringify(formData)
                });

                const data = await res.json();

                if (data.statusCode === "SUCCESS" && data.responseData && data.responseData.token) {
                    sessionStorage.setItem("token", data.responseData.token);
                    sessionStorage.setItem("role", data.responseData.role);
                    sessionStorage.setItem("userName", data.responseData.userName);
                    window.location.href = "employee.php";
                } else {
                    alert(" " + data.statusdescription);
                }

            } catch (error) {
                alert(" Error: " + error.message);
            }
        });
    </script>
</body>
</html>
