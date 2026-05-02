let name,age,gender,mail,phno,username,password,gradeelement,grade;

function showDetails(){

    name = document.getElementById("name").value;
    age = document.getElementById("age").value;
    mail = document.getElementById("mail").value;
    phno = document.getElementById("phoneNo").value;
    username = document.getElementById("userName").value;
    password = document.getElementById("password").value;

    gender = document.querySelector('input[name="gender"]:checked').value;

    grade = document.getElementById("grade");
    gradeelement = grade.options[grade.selectedIndex].text;

    alert(
        "Name: " + name +
        "\nAge: " + age +
        "\nGender: " + gender +
        "\nMail: " + mail +
        "\nPhone No: " + phno +
        "\nGrade: " + gradeelement +
        "\nUsername: " + username +
        "\nPassword: " + password
    );
}