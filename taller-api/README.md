# Taller API REST — validación del entorno

## Objetivo
Validar Java 21, Maven 3, Spring Boot 4.0.10, VS Code, Bruno y Git con una API de productos ficticios en memoria. No requiere base de datos ni credenciales. Los datos se reinician al detener la aplicación.

## Abrir y compilar
1. Extrae el ZIP en una carpeta autorizada. Detén el proyecto demo anterior para liberar el puerto 8080.
2. VS Code > File > Open Folder: selecciona taller-api (la carpeta que contiene pom.xml).
3. Comprueba Java: Configure Java Runtime (Ctrl+Shift+P): selecciona el JDK 21 instalado. JAVA_HOME debe apuntar a la raíz del JDK, no a bin.
4. El proyecto configura preferMavenWrapper=false para usar Maven corporativo. No contiene wrapper. Usa únicamente terminales autorizadas. En CMD autorizado puedes verificar `mvn -version` (Maven 3 y Java 21).
5. En el panel MAVEN > taller-api > Lifecycle ejecuta clean, luego test y luego install. Cada uno debe terminar con BUILD SUCCESS. Las pruebas verifican el contexto Spring y operaciones del controlador (no son pruebas HTTP).
6. Abre src/main/java/com/example/taller/TallerApplication.java y pulsa Run sobre main. Busca Started TallerApplication y Tomcat started on port 8080. El servidor escucha solo en loopback.

## Pruebas HTTP
En Bruno, Open Collection y selecciona la carpeta bruno de este proyecto. Ejecuta las peticiones numeradas. No necesitas autenticación.

| Petición | Resultado esperado |
|---|---|
| GET /actuator/health | 200, status UP |
| GET /api/productos | 200, Cuaderno y Lapiz inicialmente |
| GET /api/productos/1 | 200, Cuaderno |
| POST /api/productos con {"nombre":"Regla"} | 201, producto nuevo |
| GET /api/productos/999 | 404 |
| POST /api/productos con {"nombre":""} | 400 |

Repite Listar después de Crear: debe aparecer Regla. El primer producto creado tiene id 3; posteriores tendrán otros ids. Las pruebas de Bruno comprueban el estado HTTP; revisa también el cuerpo manualmente.

## Reto de código
En ProductoController.java cambia Cuaderno por Libreta, guarda, detén y vuelve a ejecutar la aplicación. Comprueba GET /api/productos/1. Luego agrega un tercer producto inicial con id 3 y cambia el valor inicial de secuencia a 3. Ajusta las expectativas de tamaño de la prueba operacionesProductos y vuelve a ejecutar test.

## Git
Abre Source Control (Ctrl+Shift+G), Initialize Repository, revisa los cambios, Stage y Commit con mensaje `feat: ejercicio API REST`. No publiques el repositorio. Usa la identidad autorizada si Git la solicita.

## Checklist
- [ ] Maven 3 y Java 21 en mvn -version
- [ ] clean, test e install con BUILD SUCCESS
- [ ] Spring Boot iniciado con Java 21
- [ ] Health UP y seis peticiones con estados esperados
- [ ] Reto de código completado
- [ ] Commit local realizado

## Incidencias
JAVA_HOME incorrecto: revisa raíz del JDK. Directiva de grupo: consulta soporte si bloquea el Maven autorizado. Puerto ocupado: detén demo. Dependencias no resueltas: consulta repositorio/proxy/certificados autorizados. No desactives controles de seguridad.

## Alcance de verificación
Proyecto generado para la versión Spring Boot 4.0.10 observada en el equipo del usuario. La estructura y archivos se revisaron estáticamente; la compilación Maven y las pruebas HTTP deben ejecutarse en el equipo del usuario.
