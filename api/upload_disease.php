<?php
include '../config.php';

$id = $_POST['id_disease'] ?? null;
$desc = $_POST['description'] ?? '';

if (!$id || empty($_FILES['image'])) {
    echo json_encode(["status" => "error"]);
    exit;
}

$name = time() . "_" . $_FILES['image']['name'];
$path = "../uploads/" . $name;

move_uploaded_file($_FILES['image']['tmp_name'], $path);

$sql = "INSERT INTO images (id_disease, file_name, path, description, is_verify)
        VALUES ('$id', '$name', '$path', '$desc', 0)";
$result = $conn->query($sql);

echo json_encode(["status" => "success"]);