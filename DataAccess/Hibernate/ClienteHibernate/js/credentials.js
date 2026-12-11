document.getElementById("bCheck").addEventListener("click", function (event) {

    // Get username and password from the form
    var username = document.getElementById("username").value;
    var password = document.getElementById("password").value;

    getCredentials(username, password)

})

//Function to get the Credentials (with POST)
function getCredentials(u, p) {
// Obtener los datos del formulario o crear un objeto con los datos del estudiante
let cred = {
username: u,
password: p
};

// Realizar la solicitud POST
fetch("http://localhost:8080/login", {
method: 'POST',
headers: {
    'Content-Type': 'application/json'
},
body: JSON.stringify(cred) // Convertir datos a JSON y enviar en el cuerpo de la solicitud
})
.then(response => { //Aquí el servidor responde.
// Manejar la respuesta del servidor.
if (response.ok) {
    // Si la respuesta HTTP fue exitosa, leemos el cuerpo de la respuesta
    return response.json(); // Leemos el cuerpo de la respuesta
} else {
    // Si la respuesta HTTP no fue exitosa, lanzamos un error
    throw new Error('Network response was not ok.');
}
})
.then(data => {
// Manejar el contenido de la respuesta
if (data != null) {
    // Autenticación exitosa, abrimos la página principal
    localStorage.setItem("username", data.username);
    localStorage.setItem("role", data.role);

    window.location.href = "mainPage.html"; // Redirigir a main.html
    document.getElementById("WrongCred").innerHTML = "";
} else {
    // Autenticación fallida
    document.getElementById("WrongCred").innerHTML = "Invalid username or password";
}
})
.catch(error => {
// Manejar errores de la solicitud
console.error('Error al realizar la solicitud:', error);
});
}


