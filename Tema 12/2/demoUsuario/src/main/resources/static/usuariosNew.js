const form = document.getElementById("form-usuario");

form.addEventListener("submit", function (event) {
    event.preventDefault(); // evita que recargue la página

    const usuario = document.getElementById("usuario").value;
    const password = document.getElementById("password").value;

    const nuevoUsuario = {
        usuario: usuario,
        password: password
    };

    fetch("http://localhost:8080/usuarios", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(nuevoUsuario)
    }).then(() => {
        // volver al listado
        window.location.href = "usuarios.html";
    });
});