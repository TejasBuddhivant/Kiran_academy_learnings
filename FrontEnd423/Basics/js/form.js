function checkLogin(){

    let username = document.getElementById("username").value;
    let password = document.getElementById("password").value;
if(username === "admin" && password === "admin"){
    // alert("Login successful");
    document.writeln("Login successful");
    window.location.href = '/Basics/Page_1.html';
}else{
    // alert("Login failed");
    document.writeln("Login failed");
}
}
document.writeln("hello world");