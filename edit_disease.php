<?php

include 'config.php';

$id_disease = $_GET["id_disease"];

$sql = "SELECT * FROM diseases WHERE id_disease='$id_disease'";
$diseases = $conn->query($sql);

if (isset($_POST["capnhat"])) {
    $name = $_POST["name"];
    $is_danger = $_POST["is_danger"];

    $sql = "UPDATE diseases SET name='$name', is_danger='$is_danger' WHERE id_disease='$id_disease'";
    if ($conn->query($sql) === TRUE) {
        echo "Record updated successfully";
        header("Location: list_diseases.php");
    } else {
        echo "Error updating record: " . $conn->error;
    }
}

?>

<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Edit disease</title>
</head>

<body>
    <h1>Edit disease</h1>
    <form action="" method="post">
        <?php
        foreach ($diseases as $disease) {
        ?>
            <label for="name">Name:</label>
            <input type="text" id="name" name="name" required value="<?php echo $disease['name']; ?>"><br><br>
            <label for="is_danger">Is danger:</label>
            <input type="checkbox" id="is_danger" name="is_danger" value="1"
                <?php echo ($disease['is_danger'] ? 'checked' : ''); ?>> <br><br>
            <input type="submit" value="Edit" name="capnhat" id="capnhat">
        <?php
        }
        ?>
    </form>
</body>

</html>