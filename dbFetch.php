<?php
$servername = "localhost";
$username = "root";
$password = "root";
$dbname = "user"; 


$conn = new mysqli($servername, $username, $password, $dbname);


if ($conn->connect_error) {
    die(" Connection failed: " . $conn->connect_error);
}


$sql = "SELECT id, active, create_date, email, name, password, updated_date FROM users";
$result = $conn->query($sql);


if ($result->num_rows > 0) {
  
    echo "<table border='1' cellpadding='10'>";
    echo "<tr>
            <th>ID</th>
            <th>Active</th>
            <th>Create Date</th>
            <th>Email</th>
            <th>Name</th>
            <th>Password</th>
            <th>Updated Date</th>
          </tr>";

    while($row = $result->fetch_assoc()) {
        echo "<tr>";
        echo "<td>". $row["id"] ."</td>";
        echo "<td>". ($row["active"] == "\x01" ? "Yes" : "No") ."</td>";
        echo "<td>". $row["create_date"] ."</td>";
        echo "<td>". $row["email"] ."</td>";
        echo "<td>". $row["name"] ."</td>";
        echo "<td>". $row["password"] ."</td>";
        echo "<td>". $row["updated_date"] ."</td>";
        echo "</tr>";
    }

    echo "</table>";
} else {
    echo "No records found.";
}

$conn->close();
?>
