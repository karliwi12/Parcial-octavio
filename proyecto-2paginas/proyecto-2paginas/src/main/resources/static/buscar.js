

var urlApi = "/api/personas";

// Guardamos todos para filtrar sin volver a llamar la API
var todasLasPersonas = [];


function precargarPersonas() {

  fetch(urlApi)
    .then(function(respuesta) {
      return respuesta.json();
    })
    .then(function(listaDePersonas) {
      todasLasPersonas = listaDePersonas;
    })
    .catch(function(error) {
      console.error("Error al precargar personas:", error);
    });
}


function buscar() {

  var campoBusqueda     = document.getElementById("campoBusqueda");
  var botonLimpiar      = document.getElementById("botonLimpiar");
  var mensajeInicial    = document.getElementById("mensajeInicial");
  var mensajeError      = document.getElementById("mensajeError");
  var contenedor        = document.getElementById("contenedorResultados");
  var textoBuscado      = campoBusqueda.value.toLowerCase().trim();

  // Escondemos el mensaje inicial
  mensajeInicial.classList.add("oculto");
  mensajeError.classList.add("oculto");

  // Si el campo está vacío, avisamos
  if (textoBuscado === "") {
    contenedor.innerHTML = "<p class='sin-resultados'>✏️ Escribe algo para buscar.</p>";
    botonLimpiar.classList.add("oculto");
    return;
  }

  // Filtramos por nombre O por correo
  var filtradas = todasLasPersonas.filter(function(persona) {
    var enNombre = persona.nombre.toLowerCase().includes(textoBuscado);
    var enCorreo = persona.correo.toLowerCase().includes(textoBuscado);
    return enNombre || enCorreo;
  });

  // Mostramos botón limpiar
  botonLimpiar.classList.remove("oculto");

  // Dibujamos los resultados
  dibujarResultados(filtradas, textoBuscado);
}


function dibujarResultados(lista, textoBuscado) {

  var contenedor = document.getElementById("contenedorResultados");

  if (lista.length === 0) {
    contenedor.innerHTML = "<p class='sin-resultados'>😕 No se encontró ningún contacto con ese texto.</p>";
    return;
  }

  contenedor.innerHTML = "";

  // Mostramos cuántos resultados hubo
  var encabezado = document.createElement("p");
  encabezado.classList.add("contador-resultados");
  encabezado.textContent = lista.length + " resultado(s) para: \"" + textoBuscado + "\"";
  contenedor.appendChild(encabezado);

  lista.forEach(function(persona, indice) {

    var tarjeta = document.createElement("div");
    tarjeta.classList.add("tarjeta");
    tarjeta.style.animationDelay = (indice * 0.06) + "s";

    tarjeta.innerHTML =
      "<p class='tarjeta-id'>ID #" + persona.id + "</p>" +
      "<h2 class='tarjeta-nombre'>👤 " + persona.nombre + "</h2>" +
      "<p class='tarjeta-correo'>✉️ " + persona.correo + "</p>";

    contenedor.appendChild(tarjeta);
  });
}


function limpiarBusqueda() {

  var campoBusqueda  = document.getElementById("campoBusqueda");
  var botonLimpiar   = document.getElementById("botonLimpiar");
  var mensajeInicial = document.getElementById("mensajeInicial");
  var contenedor     = document.getElementById("contenedorResultados");

  campoBusqueda.value = "";
  botonLimpiar.classList.add("oculto");
  mensajeInicial.classList.remove("oculto");
  contenedor.innerHTML = "";
}


document.addEventListener("DOMContentLoaded", function() {

  precargarPersonas(); // cargamos en segundo plano

  //  Enter en el campo también dispara buscar()
  var campoBusqueda = document.getElementById("campoBusqueda");
  campoBusqueda.addEventListener("keydown", function(evento) {
    if (evento.key === "Enter") {
      buscar();
    }
  });
});
