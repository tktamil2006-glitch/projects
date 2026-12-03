const BASE_URL = "http://localhost:3002";

window.onload = getEmployees;

function addEmployee() {

    const employee = {
        id: document.getElementById("id").value,
        name: document.getElementById("name").value,
        department: document.getElementById("department").value,
        age: document.getElementById("age").value
    };

    fetch(BASE_URL + "/", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(employee)
    })
    .then(res => res.json())
    .then(() => {
        alert("Employee Added Successfully");
        getEmployees();
        clearForm();
    })
    .catch(err => console.log(err));
}

function getEmployees() {

    fetch(BASE_URL + "/getEmplo")
    .then(res => res.json())
    .then(data => {

        let rows = "";

        data.forEach(emp => {

            rows += `
            <tr>
                <td>${emp.id}</td>
                <td>${emp.name}</td>
                <td>${emp.department}</td>
                <td>${emp.age}</td>
                <td>
                    <button class="update-btn" onclick="editEmployee(${emp.id},'${emp.name}','${emp.department}',${emp.age})">
                        Edit
                    </button>

                    <button class="delete-btn" onclick="deleteEmployee(${emp.id})">
                        Delete
                    </button>
                </td>
            </tr>
            `;
        });

        document.getElementById("empTable").innerHTML = rows;
    });
}

function deleteEmployee(id) {

    fetch(BASE_URL + "/delete/" + id, {
        method: "DELETE"
    })
    .then(res => res.text())
    .then(msg => {
        alert(msg);
        getEmployees();
    });
}

function editEmployee(id, name, department, age) {

    document.getElementById("id").value = id;
    document.getElementById("name").value = name;
    document.getElementById("department").value = department;
    document.getElementById("age").value = age;

    const btn = document.querySelector("button");

    btn.innerText = "Update Employee";

    btn.onclick = function () {
        updateEmployee(id);
    };
}

function updateEmployee(id) {

    const employee = {
        id: id,
        name: document.getElementById("name").value,
        department: document.getElementById("department").value,
        age: document.getElementById("age").value
    };

    fetch(BASE_URL + "/update/" + id, {
        method: "PUT",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(employee)
    })
    .then(res => res.json())
    .then(() => {
        alert("Employee Updated Successfully");
        getEmployees();
        clearForm();

        location.reload();
    });
}

function clearForm() {
    document.getElementById("id").value = "";
    document.getElementById("name").value = "";
    document.getElementById("department").value = "";
    document.getElementById("age").value = "";
}