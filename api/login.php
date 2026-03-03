<?php
include '../config.php';

$raw    = file_get_contents('php://input');
$input  = json_decode($raw, true);

$email    = trim($input['email'] ?? '');
$password = $input['password'] ?? '';

$sql = "SELECT * FROM users WHERE email = '$email' AND password = MD5('$password')";
$result = $conn->query($sql);
$user = $result->fetch_assoc();

if (!$user) {
    echo json_encode(['success' => false, 'message' => 'Email hoặc mật khẩu không đúng']);
    exit;
}

echo json_encode([
    'success'   => true,
    'user_id'   => (int) $user['id_user'],
    'full_name' => $user['full_name'],
    'email'     => $user['email'],
]);
exit;