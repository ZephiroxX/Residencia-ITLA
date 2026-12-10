*🏢 Residencia Virtual*

¿Este estudiante vive aquí? Ahora el sistema lo responde.

Programación 1 · Proyecto Final · Equipo 2 · Java Swing

🎯 El problema

En la entrada del edificio, los encargados no tenían forma rápida de saber si quien entraba era un estudiante de residencia o alguien externo. Sin un registro centralizado, el control dependía de la memoria y de la buena fe.

💡 Nuestra solución

Residencia Virtual es un programa de escritorio donde la administración registra a los estudiantes residentes y los ubica en un módulo y una habitación. Cuando alguien intenta entrar, basta con consultar el sistema para confirmar si pertenece o no a la residencia.

Además del registro de estudiantes, el programa permite:

🏗️ Configurar los módulos del edificio (cuántos por piso, para qué género y si están activos).
🚨 Llevar el control de incidencias, con su estado y fechas de apertura y cierre.
🔎 Buscar rápidamente estudiantes, módulos e incidencias desde cada pantalla.
🖼️ Recorrido por el programa

===================================================

 Qué se hace aquí
1	Inicio de sesión	Entrar con usuario y contraseña, o crear una cuenta con Regístrate.
<img width="1442" height="811" alt="imagen_2026-12-09_204322506" src="https://github.com/user-attachments/assets/58b83327-ad91-4b37-8b06-6a2fc2e8efdf" />

2	Registro	Crear la cuenta con nombre, apellidos, teléfono, correo y contraseña.
<img width="1002" height="772" alt="image" src="https://github.com/user-attachments/assets/3e63c892-c8ad-4cf8-bad1-7c4bd2232e6d" />

3	Estudiantes	Registrar, buscar, actualizar o eliminar estudiantes de residencia.
<img width="905" height="877" alt="image" src="https://github.com/user-attachments/assets/a1413117-12b4-4522-a97f-f5064f959937" />

4	Módulos	Definir cantidad por piso, género permitido y estado (activo/inactivo).
<img width="902" height="882" alt="image" src="https://github.com/user-attachments/assets/09960064-d6e8-45a3-9cc9-e9d410da01fc" />

5	Incidencias	Reportar y dar seguimiento a lo que ocurra en la residencia.
<img width="902" height="882" alt="image" src="https://github.com/user-attachments/assets/b81fc5f3-049a-4fc0-b47b-5714843f608a" />

Desde cualquier pantalla de gestión, el menú lateral lleva a Estudiante, Módulos, Incidencias o Salir.

🗄️ Modelo de datos

Las 11 tablas de la base de datos, agrupadas por lo que resuelven:

🔐 Acceso al sistema

Tabla	Para qué sirve
Rol	Tipos de usuario.
Usuario	Cuentas de quienes usan el programa.
Telefono_Usuario	Teléfonos de cada usuario.

🎓 Estudiantes

Tabla	Para qué sirve
Carrera	Carreras disponibles.
Estudiante	Datos de cada residente.
Telefono_Estudiante	Teléfonos de cada estudiante.

🛏️ Alojamiento

Tabla	Para qué sirve
Modulo	Módulos del edificio (por piso, género y estado).
Habitacion	Habitaciones del edificio.
Asignacion_Habitacion	Qué estudiante ocupa qué habitación.
Zona_Comun	Áreas compartidas de la residencia.

📋 Seguimiento

Tabla	Para qué sirve
Incidencias	Reportes con estado, fecha de apertura y de cierre.
▶️ Cómo ejecutarlo

⚠️ Completar los datos marcados con ___ antes de publicar.

Necesitas: Java ___ · Base de datos ___ · Driver JDBC ___ · IDE ___

bash
# 1. Clonar el proyecto
git clone <URL-DEL-REPOSITORIO>
Crea la base de datos y ejecuta el script de las 11 tablas.
Ajusta la conexión (URL, usuario y contraseña) en la clase correspondiente.
Agrega el driver JDBC a las librerías del proyecto.
Ejecuta el proyecto empezando por la pantalla de inicio de sesión.


👥 Quién hizo qué

El trabajo se dividió en tres frentes:

🗃️ Base de datos(Backend)

Wilkin Matos — 2026-1162

Christopher Sosa — 2026-0199

🎨 Parte gráfica (Frontend)

Alondra Alcántara — 2026-0149

Breidy Martínez — 2026-0189

💬 Documentacion

Yomairy Mercedes - 2026-0084

Joshua Mariano - 2026-0119


<div align="center"> <sub>Proyecto Final de Programación 1 · Equipo 2</sub> </div>
