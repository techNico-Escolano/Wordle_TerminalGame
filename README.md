# 🟩🟨⬜ Wordle Terminal Game - Java

¡Bienvenido a mi versión de **Wordle** para consola! Este proyecto es una recreación en **Java** del exitoso juego de adivinar palabras, diseñado para jugarse de principio a fin desde la terminal con una interfaz visual rica en colores.

## ✨ Características Principales

* **Mecánicas Clásicas:** Dispones de 6 intentos para adivinar una palabra secreta elegida al azar.
* **Feedback Visual Completo:** * 🟩 **Verde:** Letra correcta en la posición correcta.
  * 🟨 **Amarillo:** La letra existe en la palabra, pero en otra posición.
  * ⬜ **Gris:** La letra no pertenece a la palabra secreta.
* **Teclado QWERTY Dinámico:** A medida que juegas, se dibuja un teclado en pantalla que actualiza los colores de las letras que ya has usado, ayudándote a pensar tu próximo movimiento.
* **Validación por Diccionario:** El juego verifica que la palabra introducida exista realmente leyendo un archivo `.txt` externo con miles de palabras.

## 🛠️ Tecnologías Utilizadas

* **Lenguaje:** Java 8+
* **Interfaz:** Consola/Terminal con códigos de escape ANSI.
* **Lógica:** Manejo de Arrays, ArrayLists, lectura de ficheros (I/O) y separación en clases utilitarias.

## 🚀 Instalación y Ejecución

1. **Clona este repositorio:**
   ```bash
   git clone [https://github.com/tu-usuario/tu-repositorio-wordle.git](https://github.com/tu-usuario/tu-repositorio-wordle.git)
   cd tu-repositorio-wordle
