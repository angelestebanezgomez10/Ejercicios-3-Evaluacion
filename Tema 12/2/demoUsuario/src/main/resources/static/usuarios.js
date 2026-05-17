fetch("http://localhost:8080/usuarios")
    .then(response => response.json())
    .then(usuarios => {
        const tabla = document.getElementById("tabla-usuarios");

        usuarios.forEach(u => {
            const fila = document.createElement("tr");

            const tdId = document.createElement("td");
            tdId.textContent = u.id;

            const tdUsuario = document.createElement("td");
            tdUsuario.textContent = u.usuario;

            const tdPassword = document.createElement("td");
            tdPassword.textContent = u.password;

            fila.appendChild(tdId);
            fila.appendChild(tdUsuario);
            fila.appendChild(tdPassword);

            tabla.appendChild(fila);
        });
    });