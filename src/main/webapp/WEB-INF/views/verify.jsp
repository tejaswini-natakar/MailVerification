<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Verify OTP</title>
</head>
<body>

<h2>${message}</h2>

<form action="verify" method="post">

<input type="text"
       name="userOtp"
       placeholder="Enter OTP"
       required>

<button type="submit">
Verify OTP
</button>

</form>

</body>
</html>