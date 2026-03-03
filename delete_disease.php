<?php

include 'config.php';


$id_disease = $_GET["id_disease"];

$sql = "DELETE FROM images WHERE id_disease='$id_disease'";
$images = $conn->query($sql);

$sql = "DELETE FROM diseases WHERE id_disease='$id_disease'";
$diseases = $conn->query($sql);

header("Location: list_diseases.php");
