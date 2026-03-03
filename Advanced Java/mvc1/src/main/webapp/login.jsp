<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Spring MVC Home</title>

<style>

/* ===== Reset ===== */
*{
    margin:0;
    padding:0;
    box-sizing:border-box;
    font-family: "Segoe UI", Arial, sans-serif;
}

/* ===== Body ===== */
body{
    background: linear-gradient(135deg,#0f2027,#203a43,#2c5364);
    color:#fff;
    min-height:100vh;
    display:flex;
    flex-direction:column;
}

/* ===== Navbar ===== */
.navbar{
    width:100%;
    padding:18px 40px;
    background:rgba(0,0,0,0.3);
    display:flex;
    justify-content:space-between;
    align-items:center;
}

.navbar h2{
    font-weight:600;
}

.navbar a{
    color:white;
    text-decoration:none;
    margin-left:20px;
    font-size:14px;
}

/* ===== Main Container ===== */
.main{
    flex:1;
    display:flex;
    justify-content:center;
    align-items:center;
}

/* ===== Card ===== */
.card{
    width:520px;
    background:rgba(255,255,255,0.08);
    backdrop-filter:blur(12px);
    padding:40px;
    border-radius:16px;
    text-align:center;
    box-shadow:0 12px 30px rgba(0,0,0,0.4);
}

.card h1{
    font-size:34px;
    margin-bottom:12px;
}

.card p{
    color:#ddd;
    margin-bottom:25px;
}

/* ===== Button ===== */
.btn{
    padding:12px 26px;
    border:none;
    border-radius:8px;
    background:linear-gradient(90deg,#00c6ff,#0072ff);
    color:white;
    font-weight:bold;
    cursor:pointer;
    transition:0.3s;
}

.btn:hover{
    transform:translateY(-2px);
    box-shadow:0 6px 14px rgba(0,0,0,0.3);
}

/* ===== Footer ===== */
.footer{
    text-align:center;
    padding:14px;
    font-size:13px;
    background:rgba(0,0,0,0.2);
}

</style>

</head>

<body>

<!-- ===== Navbar ===== -->
<div class="navbar">
    <h2>Spring MVC Demo</h2>
    <div>
        <a href="#">Home</a>
        <a href="#">Docs</a>
        <a href="#">Contact</a>
    </div>
</div>

<!-- ===== Main Content ===== -->
<div class="main">
    <div class="card">
        <h1>HI Bro 👋</h1>
        <p>Your Spring MVC controller successfully rendered this JSP view.</p>
        <button class="btn">Project Running ✔</button>
    </div>
</div>

<!-- ===== Footer ===== -->
<div class="footer">
    © 2026 Spring MVC Project
</div>

</body>
</html>