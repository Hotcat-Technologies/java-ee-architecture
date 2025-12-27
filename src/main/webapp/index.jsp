<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Employee Management</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>

<body class="bg-light">

<div class="container mt-4">
    <h2 class="text-center mb-4">Employee Management System</h2>

    <div class="row">

<%--Add emploee--%>
        <div class="col-md-4 mb-3">
            <div class="card shadow">
                <div class="card-header bg-success text-white">Add Employee</div>
                <div class="card-body">
                    <form onsubmit="return false;">
                        <div class="mb-2">
                            <label>NIC</label>
                            <input type="text" class="form-control" id="saveNic" required>
                        </div>
                        <div class="mb-2">
                            <label>Name</label>
                            <input type="text" class="form-control" id="saveName" required>
                        </div>
                        <div class="mb-2">
                            <label>Age</label>
                            <input type="number" class="form-control" id="saveAge" required>
                        </div>
                        <div class="mb-3">
                            <label>Salary</label>
                            <input type="number" class="form-control" id="saveSalary" required>
                        </div>
                        <button type="button" class="btn btn-success w-100" onclick="saveEmployee()">
                            Save Employee
                        </button>
                    </form>
                </div>
            </div>
        </div>

<%--Employee List--%>
        <div class="col-md-8">
            <div class="card shadow">

                <div class="card-header bg-dark text-white d-flex justify-content-between align-items-center">
                    <span>Employee List</span>
                    <div class="d-flex">
                        <input type="text" id="searchNic" class="form-control form-control-sm me-2"
                               placeholder="Enter NIC">
                        <button class="btn btn-sm btn-primary" onclick="searchEmployee()">Search</button>
                        <button class="btn btn-sm btn-secondary ms-2" onclick="loadAllEmployees()">Reset</button>
                    </div>
                </div>

                <div class="card-body table-responsive">
                    <table class="table table-bordered table-hover">
                        <thead class="table-dark">
                        <tr>
                            <th>NIC</th>
                            <th>Name</th>
                            <th>Age</th>
                            <th>Salary</th>
                            <th>Action</th>
                        </tr>
                        </thead>
                        <tbody id="employeeTableBody"></tbody>
                    </table>
                </div>
            </div>
        </div>

    </div>
</div>

<%--Update model--%>
<div class="modal fade" id="updateModal">
    <div class="modal-dialog">
        <div class="modal-content">
            <form onsubmit="return false;">
                <div class="modal-header bg-warning">
                    <h5 class="modal-title">Update Employee</h5>
                    <button class="btn-close" data-bs-dismiss="modal"></button>
                </div>

                <div class="modal-body">
                    <input type="hidden" id="uNic">

                    <div class="mb-2">
                        <label>Name</label>
                        <input type="text" id="uName" class="form-control">
                    </div>
                    <div class="mb-2">
                        <label>Age</label>
                        <input type="number" id="uAge" class="form-control">
                    </div>
                    <div class="mb-2">
                        <label>Salary</label>
                        <input type="number" id="uSalary" class="form-control">
                    </div>
                </div>

                <div class="modal-footer">
                    <button type="button" class="btn btn-warning" onclick="updateEmployee()">Update</button>
                    <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Cancel</button>
                </div>
            </form>
        </div>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>

<script>
    const API_URL = 'http://localhost:8080/demoEE_war_exploded/employees';

    document.addEventListener("DOMContentLoaded", loadAllEmployees);

    // Load All Employees
    function loadAllEmployees() {
        fetch(API_URL)
            .then(res => res.json())
            .then(data => {
                const table = document.getElementById("employeeTableBody");
                table.innerHTML = "";

                data.forEach(emp => {
                    let row = "<tr>";
                    row += "<td>" + emp.nic + "</td>";
                    row += "<td>" + emp.name + "</td>";
                    row += "<td>" + emp.age + "</td>";
                    row += "<td>" + emp.salary + "</td>";
                    row += "<td>"
                        + "<button class='btn btn-sm btn-warning' "
                        + "onclick='openUpdateModal("
                        + JSON.stringify(emp).replace(/\"/g, '&quot;')
                        + ")'>Update</button> "
                        + "<button class='btn btn-sm btn-danger' "
                        + "onclick='confirmDelete(\"" + emp.nic + "\")'>Delete</button>"
                        + "</td>";
                    row += "</tr>";

                    table.innerHTML += row;
                });
            });
    }

    //Save Employee
    function saveEmployee() {
        const emp = {
            nic: saveNic.value,
            name: saveName.value,
            age: saveAge.value,
            salary: saveSalary.value
        };

        fetch(API_URL, {
            method: 'POST',
            headers: {'Content-Type': 'application/json'},
            body: JSON.stringify(emp)
        }).then(() => {
            loadAllEmployees();
            saveNic.value = "";
            saveName.value = "";
            saveAge.value = "";
            saveSalary.value = "";
        });
    }

    //Search Employee
    function searchEmployee() {
        const nicVal = searchNic.value.trim();

        if (nicVal === "") {
            loadAllEmployees();
            return;
        }

        fetch(API_URL + "?nic=" + nicVal)
            .then(res => {
                if (!res.ok) throw new Error();
                return res.json();
            })
            .then(emp => {
                const table = document.getElementById("employeeTableBody");
                table.innerHTML = "";

                let row = "<tr>";
                row += "<td>" + emp.nic + "</td>";
                row += "<td>" + emp.name + "</td>";
                row += "<td>" + emp.age + "</td>";
                row += "<td>" + emp.salary + "</td>";
                row += "<td>"
                    + "<button class='btn btn-sm btn-warning' "
                    + "onclick='openUpdateModal("
                    + JSON.stringify(emp).replace(/\"/g, '&quot;')
                    + ")'>Update</button> "
                    + "<button class='btn btn-sm btn-danger' "
                    + "onclick='confirmDelete(\"" + emp.nic + "\")'>Delete</button>"
                    + "</td>";
                row += "</tr>";

                table.innerHTML = row;
            })
            .catch(() => alert("Employee not found"));
    }

    //model open
    function openUpdateModal(emp) {
        uNic.value = emp.nic;
        uName.value = emp.name;
        uAge.value = emp.age;
        uSalary.value = emp.salary;

        new bootstrap.Modal(document.getElementById("updateModal")).show();
    }

    //Update Employee
    function updateEmployee() {
        const emp = {
            nic: uNic.value,
            name: uName.value,
            age: uAge.value,
            salary: uSalary.value
        };

        fetch(API_URL, {
            method: 'PUT',
            headers: {'Content-Type': 'application/json'},
            body: JSON.stringify(emp)
        })
            .then(res => res.text())
            .then(msg => {
                alert(msg);
                loadAllEmployees();
                bootstrap.Modal.getInstance(document.getElementById("updateModal")).hide();
            });
    }

    //Delete Employee
    function confirmDelete(nic) {
        if (!confirm("Are you sure you want to delete employee : " + nic + " ?")) return;

        fetch(API_URL + "?id=" + nic, {method: 'DELETE'})
            .then(res => res.text())
            .then(msg => {
                alert(msg);
                loadAllEmployees();
            });
    }
</script>

</body>
</html>

