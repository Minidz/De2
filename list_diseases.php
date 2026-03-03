<?php

include 'config.php';

$sql = "SELECT * FROM diseases";
$diseases = $conn->query($sql);

?>

<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>List diseases</title>
</head>

<body>
    <h1>List diseases</h1>
    <button><a href="index.php">Logout</a></button> <br><br>
    <table border="1">
        <tr>
            <th>Id</th>
            <th>Name</th>
            <th>Is danger</th>
            <th>Create at</th>
            <th>#</th>
        </tr>
        <?php
        foreach ($diseases as $disease) {
        ?>
            <tr>
                <td><?php echo $disease['id_disease']; ?></td>
                <td><?php echo $disease['name']; ?></td>
                <td><?php echo ($disease['is_danger'] ? 'Yes' : 'No'); ?></td>
                <td><?php echo $disease['created_at']; ?></td>
                <td>
                    <a href="edit_disease.php?id_disease=<?php echo $disease['id_disease']; ?>">Edit</a>
                    <a href="delete_disease.php?id_disease=<?php echo $disease['id_disease']; ?>">Delete</a>
            </tr>
        <?php
        }
        ?>
    </table>

</body>

</html>