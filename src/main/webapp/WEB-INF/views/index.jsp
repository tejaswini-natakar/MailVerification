<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>OTP Generator</title>

<style>

body{
    font-family:Arial;
    background:#f0f4f8;
    display:flex;
    justify-content:center;
    align-items:center;
    height:100vh;
}

.container{
    background:white;
    padding:40px;
    border-radius:10px;
    width:350px;
    text-align:center;
    box-shadow:0 0 10px gray;
}

input{
    width:100%;
    padding:10px;
    margin-top:15px;
}

button{
    margin-top:20px;
    padding:10px;
    width:100%;
    background:blue;
    color:white;
    border:none;
}

</style>

</head>
<body>

<div class="container">

<h2>Email OTP Verification</h2>

<form action="generate" method="post">

<input type="email"
       name="email"
       placeholder="Enter Email"
       required>

<button type="submit">
Send OTP
</button>

</form>

</div>

</body>
</html>