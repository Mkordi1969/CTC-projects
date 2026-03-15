<%-- 
    Document   : contactUs.jsp
    Created on : Aug 25, 2021, 9:25:32 PM
    Author     : maddi
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Contact Us</title>
<style>
* {box-sizing: border-box;}

body {
  margin: 0;
  font-family: Arial;
}

.topnav {
  overflow: hidden;
  background-color: #e9e9e9;
}

.topnav a {
  float: left;
  display: block;
  color: black;
  text-align: center;
  padding: 14px 16px;
  text-decoration: none;
  font-size: 17px;
}

.topnav a:hover {
  background-color: #ddd;
  color: black;
}

.topnav a.active {
  background-color: #2196F3;
  color: white;
}

.topnav .search-container {
  float: right;
}

.topnav input[type=text] {
  padding: 6px;
  margin-top: 8px;
  font-size: 17px;
  border: none;
}

.topnav .search-container button {
  float: right;
  padding: 6px 10px;
  margin-top: 8px;
  margin-right: 16px;
  background: #ddd;
  font-size: 17px;
  border: none;
  cursor: pointer;
}

.topnav .search-container button:hover {
  background: #ccc;
}

@media screen and (max-width: 600px) {
  .topnav .search-container {
    float: none;
  }
  .topnav a, .topnav input[type=text], .topnav .search-container button {
    float: none;
    display: block;
    text-align: left;
    width: 100%;
    margin: 0;
    padding: 14px;
  }
  .topnav input[type=text] {
    border: 1px solid #ccc;  
  }
}
</style>
</head>
<body>

<div class="topnav">
  <a class="active" href="contactUs.jsp">Contact Us</a>
  <a href="index.html">Home</a>
  <a href="aboutUs.jsp">About Us</a>
  <div class="search-container">
    <form action="/action_page.php">
      <input type="text" placeholder="Search.." name="search">
      <button type="submit"><i class="fa fa-search"></i></button>
    </form>
  </div>
</div>
<div style="padding-left:16px">
    <h1>Need to get in contact with us? We are here to listen!</h1>
</div>    
    <form name='Contact Us'>
        <label for='name'>Your name:</label><br>
        <input type='text' id='name' name='name' required><br>
        <label for='email'>Your email:</label><br>
        <input type='text' id='email' name='email' onblur="validateEmail(this);" required><br>
        <label for='message'>Your message for us:</label><br>
        <textarea name='contactMsg' rows='20' cols='70' required></textarea><br>
        <input type='submit' value='Send'>
        <input type='reset' value='Clear'>
    </form>
    <script>
        function validateEmail(email) {
            var reg = /^([A-Za-z0-9_\-\.])+\@([A-Za-z0-9_\-\.])+\.([A-Za-z]{2,4})$/;
            if (reg.test(email.value) == false) {
                alert('Invalid Email Address');
                return false;
            }
            return true;
        }
    </script>
</body>
</html>
