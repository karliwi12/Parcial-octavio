

var urlApi = "/api/personas";


function cargarPersonas() {

  var mensajeCargando = document.getElementById("mensajeCargando");
  var mensajeError    = document.getElementById("mensajeError");
  var contenedor      = document.getElementById("contenedorPersonas");
  var contador        = document.getElementById("contadorPersonas");

  mensajeCargando.classList.remove("oculto");
  mensajeError.classList.add("oculto");
  contenedor.innerHTML = "";

  // fetch() llama al @GetMapping("/personas") del Controller
  fetch(urlApi)

    .then(function(respuesta) {
      if (!respuesta.ok) {
        throw new Error("Error del servidor: " + respuesta.status);
      }
      return respuesta.json();
    })

    .then(function(listaDePersonas) {
      mensajeCargando.classList.add("oculto");
      contador.textContent = listaDePersonas.length + " contactos";
      dibujarTarjetas(listaDePersonas, "contenedorPersonas");
    })

    .catch(function(error) {
      mensajeCargando.classList.add("oculto");
      mensajeError.classList.remove("oculto");
      console.error("Error al llamar a la API:", error);
    });
}

// -----------------------------------------------
// Función: dibuja tarjetas en el contenedor dado
// -----------------------------------------------
function dibujarTarjetas(lista, idContenedor) {

  var contenedor = document.getElementById(idContenedor);

  if (lista.length === 0) {
    contenedor.innerHTML = "<p class='sin-resultados'>😕 No se encontraron contactos.</p>";
    return;
  }

  contenedor.innerHTML = "";

  lista.forEach(function(persona, indice) {

    var tarjeta = document.createElement("div");
    tarjeta.classList.add("tarjeta");
    tarjeta.style.animationDelay = (indice * 0.04) + "s";

    tarjeta.innerHTML =
      "<p class='tarjeta-id'>ID #" + persona.id + "</p>" +
      "<h2 class='tarjeta-nombre'>👤 " + persona.nombre + "</h2>" +
      "<p class='tarjeta-correo'>✉️ " + persona.correo + "</p>";

    contenedor.appendChild(tarjeta);
  });
}

// Arrancamos cuando el HTML esté listo
document.addEventListener("DOMContentLoaded", function() {
  cargarPersonas();
});
