<!DOCTYPE html>
<html>
<head>
    <title>Employee Management</title>
    <!-- Bootstrap CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <!-- FontAwesome for icons -->
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.2/css/all.min.css">
    <style>
        body { background-color: #f8f9fa; padding: 20px; }
        #employeeTable th, #employeeTable td { vertical-align: middle; }
        .dropdown-menu button {
            border: none; background: none; width: 100%; text-align: left; padding: 5px 15px;
        }
        .dropdown-menu button:hover { background-color: #f1f1f1; }
        .action-btn {
            background: none;
            border: none;
            padding: 0;
            font-size: 18px;
            color: #000;
        }
        .action-btn::after {
            display: none !important; /* remove dropdown arrow */
        }
    </style>
</head>
<body>
<div class="container">
    <div class="d-flex justify-content-between align-items-center mb-3">
        <h2>Employee List</h2>
        <button id="createBtn" class="btn btn-primary" data-bs-toggle="modal" data-bs-target="#createModal">Create Employee</button>
    </div>

    <table class="table table-striped table-bordered" id="employeeTable">
        <thead class="table-dark">
            <tr>
                <th></th><th>Name</th><th>Department</th><th>Salary</th>
            </tr>
        </thead>
        <tbody></tbody>
    </table>
</div>

<!-- Create Employee Modal -->
<div class="modal fade" id="createModal" tabindex="-1" aria-hidden="true">
  <div class="modal-dialog">
    <div class="modal-content">
      <form id="createEmployeeForm">
        <div class="modal-header">
          <h5 class="modal-title">Create Employee</h5>
          <button type="button" class="btn-close" data-bs-dismiss="modal"></button>
        </div>
        <div class="modal-body">
          <div class="mb-3"><input type="text" name="name" class="form-control" placeholder="Name" required></div>
          <div class="mb-3"><input type="text" name="department" class="form-control" placeholder="Department" required></div>
          <div class="mb-3"><input type="number" name="salary" class="form-control" placeholder="Salary" required></div>
        </div>
        <div class="modal-footer">
          <button type="submit" class="btn btn-success">Save</button>
          <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Cancel</button>
        </div>
      </form>
    </div>
  </div>
</div>

<!-- Update Employee Modal -->
<div class="modal fade" id="updateModal" tabindex="-1" aria-hidden="true">
  <div class="modal-dialog">
    <div class="modal-content">
      <form id="updateEmployeeForm">
        <div class="modal-header">
          <h5 class="modal-title">Update Employee</h5>
          <button type="button" class="btn-close" data-bs-dismiss="modal"></button>
        </div>
        <div class="modal-body">
          <input type="hidden" name="id">
          <div class="mb-3"><input type="text" name="name" class="form-control" placeholder="Name" required></div>
          <div class="mb-3"><input type="text" name="department" class="form-control" placeholder="Department" required></div>
          <div class="mb-3"><input type="number" name="salary" class="form-control" placeholder="Salary" required></div>
        </div>
        <div class="modal-footer">
          <button type="submit" class="btn btn-success">Update</button>
          <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Cancel</button>
        </div>
      </form>
    </div>
  </div>
</div>

<!-- Bootstrap JS -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>

<script>
const token = sessionStorage.getItem("token");
const role = sessionStorage.getItem("role");

if (!token) {
    alert("Please login first!");
    window.location.href = "login.php";
}

if (role !== "ADMIN") {
    document.getElementById("createBtn").style.display = "none";
}

// Load employees
async function loadEmployees() {
    try {
        const res = await fetch("http://localhost:8081/Employee/Details/getAllEmployees", {
            headers: { "Authorization": "Bearer " + token, "Content-Type": "application/json" }
        });
        const data = await res.json();
        const tbody = document.querySelector("#employeeTable tbody");
        tbody.innerHTML = "";

        if (data.statusCode === "SUCCESS" && Array.isArray(data.responseData)) {
            data.responseData.forEach(emp => {
                const actions = role === "ADMIN" ? `
                    <div class="dropdown">
                        <button class="action-btn" type="button" data-bs-toggle="dropdown">
                            <i class="fas fa-ellipsis-v"></i>
                        </button>
                        <ul class="dropdown-menu">
                            <li><button onclick="editEmployee(${emp.id}, '${emp.name}', '${emp.department}', ${emp.salary})">Edit</button></li>
                            <li><button onclick="deleteEmployee(${emp.id})">Delete</button></li>
                        </ul>
                    </div>` : "";

                tbody.innerHTML += `
                    <tr>
                        <td>${actions}</td>
                        <td>${emp.name}</td>
                        <td>${emp.department}</td>
                        <td>${emp.salary}</td>
                    </tr>`;
            });
        } else {
            tbody.innerHTML = `<tr><td colspan="5">${data.statusdescription}</td></tr>`;
        }
    } catch (err) {
        alert(" Error fetching employees: " + err.message);
    }
}

loadEmployees();

// Create employee
document.getElementById("createEmployeeForm").addEventListener("submit", async function(e) {
    e.preventDefault();
    const formData = {
        name: this.name.value,
        department: this.department.value,
        salary: Number(this.salary.value)
    };

    try {
        const res = await fetch("http://localhost:8081/Employee/Details/createEmployee", {
            method: "POST",
            headers: { "Authorization": "Bearer " + token, "Content-Type": "application/json" },
            body: JSON.stringify(formData)
        });
        const data = await res.json();
        if (data.statusCode === "SUCCESS") {
            alert(" Employee created successfully!");
            bootstrap.Modal.getInstance(document.getElementById("createModal")).hide();
            loadEmployees();
        } else {
            alert("⚠️ " + data.statusdescription);
        }
    } catch (err) {
        alert(" Error: " + err.message);
    }
});

// Fill update modal
function editEmployee(id, name, department, salary) {
    const form = document.getElementById("updateEmployeeForm");
    form.id.value = id;
    form.name.value = name;
    form.department.value = department;
    form.salary.value = salary;

    const modal = new bootstrap.Modal(document.getElementById("updateModal"));
    modal.show();
}

// Update employee
document.getElementById("updateEmployeeForm").addEventListener("submit", async function(e) {
    e.preventDefault();
    const id = Number(this.id.value);

    const formData = {
        id: id,
        name: this.name.value,
        department: this.department.value,
        salary: Number(this.salary.value)
    };

    try {
        const res = await fetch(`http://localhost:8081/Employee/Details/updateEmplyeeById?id=${id}`, {
            method: "PUT",
            headers: { "Authorization": "Bearer " + token, "Content-Type": "application/json" },
            body: JSON.stringify(formData)
        });

        if (!res.ok) {
            const text = await res.text();
            throw new Error(`HTTP ${res.status} - ${text}`);
        }

        const data = await res.json();
        if (data.statusCode === "SUCCESS") {
            alert(" Employee updated successfully!");
            bootstrap.Modal.getInstance(document.getElementById("updateModal")).hide();
            loadEmployees();
        } else {
            alert("⚠️ " + data.statusdescription);
        }
    } catch (err) {
        alert("❌ Error: " + err.message);
    }
});

// Delete employee
function deleteEmployee(id) {
    if (!confirm("Are you sure you want to delete this employee?")) return;

    fetch(`http://localhost:8081/Employee/Details/deleteEmployee?id=${id}`, {
        method: "DELETE",
        headers: { "Authorization": "Bearer " + token, "Content-Type": "application/json" }
    })
    .then(res => res.json())
    .then(data => {
        alert(data.statusdescription);
        loadEmployees();
    })
    .catch(err => alert(" Error deleting employee: " + err.message));
}
</script>
</body>
</html>
