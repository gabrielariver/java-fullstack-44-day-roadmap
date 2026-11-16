# Java Full Stack Developer — 44-Day Learning Roadmap

> **Objetivo:** recuperar y consolidar mis habilidades de desarrollo de software para postular con mayor preparación a posiciones **Junior Java Developer, Backend Developer Junior y Full Stack Developer Junior**. Este repositorio documenta mi aprendizaje, mis proyectos y la evidencia de lo que puedo construir y explicar.

**Periodo:** 14 de noviembre – 27 de diciembre de 2026 (44 días).  
**Revisión final:** 28 de diciembre de 2026.  
**Enfoque:** Java · Spring Boot · PostgreSQL · Angular · Ingeniería de software · Git/GitHub · CI/CD.  
**Disponibilidad objetivo:** 5 h 30 min de trabajo enfocado, 6 días por semana; 1 día de recuperación y repaso ligero.

## 1. Resultados esperados

Al finalizar este ciclo, quiero contar con evidencia verificable de que puedo:

- [ ] Resolver problemas con Java usando estructuras de control, métodos, POO, colecciones y manejo de excepciones.
- [ ] Explicar y aplicar **Clean Code, SOLID, DRY, KISS y YAGNI** sin sobreingeniería.
- [ ] Diseñar una API REST con **Spring Boot**, validaciones, persistencia y manejo coherente de errores.
- [ ] Modelar una base de datos relacional y escribir consultas **SQL** con `JOIN`, agrupaciones y transacciones básicas.
- [ ] Escribir pruebas con **JUnit**, **Mockito** y al menos algunas pruebas de integración.
- [ ] Explicar los fundamentos de resiliencia: fallos transitorios, timeouts, reintentos, idempotencia y registro de errores; aplicar los que realmente necesite el proyecto.
- [ ] Crear una interfaz con **Angular y TypeScript** que consuma mi API.
- [ ] Utilizar Git/GitHub con commits significativos, ramas y pull requests.
- [ ] Configurar un pipeline de **GitHub Actions** que compile y ejecute las pruebas automáticamente.
- [ ] Documentar y publicar una aplicación Full Stack funcional.
- [ ] Practicar entrevistas técnicas y comenzar a postular antes de terminar el plan.

> **Criterio de éxito:** no será completar una lista de temas, sino demostrar con código, pruebas, documentación y explicaciones que puedo usar lo aprendido. Este plan no garantiza obtener empleo en 44 días.

## 2. Ruta de 44 días

| Días | Fechas | Enfoque | Evidencia / entregable |
|---|---|---|---|
| 1–7 | 14–20 nov. | Java básico: tipos, operadores, condicionales, bucles, métodos, arrays, `String`, POO inicial | Aplicación Java de consola con cálculos y validaciones |
| 8–14 | 21–27 nov. | Java intermedio: Collections, Generics, excepciones, Streams, Clean Code, SOLID, DRY, KISS, YAGNI | Refactorización orientada a objetos + pruebas unitarias |
| 15–21 | 28 nov.–4 dic. | SQL, PostgreSQL, Maven, HTTP, REST, Spring Boot, controllers, services, repositories, DTOs, JPA | API REST CRUD conectada a PostgreSQL |
| 22–28 | 5–11 dic. | JUnit, Mockito, pruebas de integración, validaciones, errores, Spring Security, logging, transacciones, resiliencia | Backend probado, protegido y documentado |
| 29–35 | 12–18 dic. | TypeScript, Angular, componentes, routing, servicios, formularios, integración | Interfaz funcional conectada al backend |
| 36–40 | 19–23 dic. | Docker básico, CI/CD, documentación, mejoras de calidad y despliegue | Aplicación desplegada o demo reproducible + pipeline verde |
| 41–44 | 24–27 dic. | Repaso de Java/Spring/SQL, algoritmos, arquitectura, simulacros de entrevistas, portafolio | Demo final + simulación técnica + CV/GitHub actualizados |

**Regla de priorización:** si el tiempo resulta insuficiente, priorizar Java, Spring Boot, SQL, pruebas y una aplicación funcional antes de añadir tecnologías o patrones secundarios. No pasar de etapa solo por una fecha si faltan fundamentos críticos.

## 3. Temario técnico

### Java Core
- [ ] Variables, tipos, operadores, condicionales y ciclos.
- [ ] Métodos, arrays y manipulación de cadenas.
- [ ] Clases, objetos, constructores y encapsulación.
- [ ] Herencia, polimorfismo, abstracción e interfaces.
- [ ] Excepciones, colecciones y generics.
- [ ] Lambdas, Streams y Optional.
- [ ] Depuración de errores y uso de Maven.

### Diseño y calidad del código
- [ ] Código legible: nombres expresivos, métodos con propósito claro, cohesión y responsabilidades.
- [ ] Refactorización segura y eliminación de duplicación innecesaria.
- [ ] **SRP:** responsabilidad única.
- [ ] **OCP:** abierto a extensión, cerrado a modificación.
- [ ] **LSP:** sustitución correcta de subtipos.
- [ ] **ISP:** interfaces pequeñas y pertinentes.
- [ ] **DIP:** dependencias basadas en abstracciones.
- [ ] **DRY:** evitar duplicar conocimiento o lógica.
- [ ] **KISS:** preferir soluciones simples y comprensibles.
- [ ] **YAGNI:** no implementar capacidades sin necesidad actual.
- [ ] Identificar cuándo una abstracción aporta valor y cuándo complica el diseño.

### SQL y backend
- [ ] Modelado relacional, claves y relaciones.
- [ ] `SELECT`, filtros, `JOIN`, `GROUP BY`, subconsultas y transacciones básicas.
- [ ] HTTP, códigos de estado y diseño REST.
- [ ] Spring Boot: controladores, servicios, repositorios e inyección de dependencias.
- [ ] DTOs, validaciones, JPA/Hibernate y manejo global de errores.
- [ ] Introducción a Spring Security, autenticación y autorización.

### Pruebas, resiliencia y operación
- [ ] Pruebas unitarias con JUnit y Mockito.
- [ ] Pruebas de integración para endpoints y persistencia.
- [ ] Casos límite, datos inválidos y errores esperados.
- [ ] Logging útil sin exponer secretos.
- [ ] Entender timeouts, reintentos y por qué deben tratarse con cuidado.
- [ ] Entender idempotencia y evitar duplicar operaciones sensibles.
- [ ] GitHub Actions para build y tests.
- [ ] Docker y despliegue básico.

### Frontend
- [ ] Fundamentos de TypeScript.
- [ ] Componentes, servicios, rutas y formularios en Angular.
- [ ] Consumir una API HTTP, mostrar errores y gestionar estados de carga.
- [ ] Integrar y probar flujos completos de usuario.

## 4. Proyecto principal: Personal Finance Manager

La aplicación evolucionará de una herramienta de consola a un producto Full Stack. No construiré módulos innecesarios antes de necesitarlos.

**Versión 1 — Consola Java**
- [ ] Registrar ingresos y gastos de ejemplo.
- [ ] Calcular saldo y porcentaje de ahorro.
- [ ] Usar métodos claros y validar entradas básicas.

**Versión 2 — Diseño orientado a objetos**
- [ ] Modelar transacciones y categorías.
- [ ] Separar lógica de negocio de entrada/salida.
- [ ] Refactorizar y justificar decisiones con Clean Code y SOLID.
- [ ] Agregar pruebas de cálculo y casos límite.

**Versión 3 — API Spring Boot**
- [ ] CRUD de transacciones y categorías.
- [ ] Persistencia en PostgreSQL.
- [ ] Validaciones, DTOs y respuestas de error coherentes.
- [ ] Pruebas unitarias y de integración.
- [ ] Seguridad básica según alcance y tiempo.

**Versión 4 — Full Stack**
- [ ] Interfaz Angular para ver, registrar y editar transacciones.
- [ ] Integración HTTP con la API.
- [ ] Gestión de estados de carga y error.
- [ ] Documentación de instalación y decisiones técnicas.
- [ ] Demo desplegada o procedimiento reproducible para levantar el sistema.

### Definición de “terminado” por funcionalidad

- [ ] Funciona para el caso esperado.
- [ ] Maneja los casos límite relevantes.
- [ ] El código tiene nombres y responsabilidades comprensibles.
- [ ] Incluye pruebas cuando el comportamiento puede automatizarse.
- [ ] Los cambios quedan documentados mediante un commit significativo.
- [ ] Puedo explicar *qué hice*, *por qué* y *qué mejoraría*.

## 5. Rutina de estudio

| Actividad | Tiempo de referencia |
|---|---:|
| Teoría y comprensión | 60 min |
| Ejercicios sin copiar soluciones | 90 min |
| Desarrollo del proyecto | 90 min |
| Recuperación activa y repaso espaciado | 30 min |
| Inglés técnico | 30 min |
| Vacantes, CV, GitHub o entrevistas | 30 min |
| **Total enfocado** | **5 h 30 min** |

**Método por tema:** comprender → explicarlo sin apuntes → implementarlo → probarlo → revisar errores → aplicarlo al proyecto → retomarlo días después.

En días de menor energía: realizar al menos una práctica breve de código y un repaso. Reservar tiempo para pausas, actividad física y descanso.

## 6. Git, GitHub y CI/CD

**Aprendizaje gradual**
- [ ] Semana 1: `git status`, `init`, `add`, `commit`, `push` y `.gitignore`.
- [ ] Semana 2: ramas, merge y resolución básica de conflictos.
- [ ] Semana 3: pull requests y revisión de diferencias.
- [ ] Semana 4: workflow de GitHub Actions para compilar y probar con Maven.
- [ ] Semanas 5–6: variables de entorno, secretos, CI/CD y despliegue.

**Flujo habitual:** crear una tarea pequeña → implementar → ejecutar pruebas → revisar `git diff` → commit descriptivo → push → PR cuando corresponda → merge.

Ejemplos de commits:

```text
feat: calculate monthly savings
refactor: extract transaction validation
test: cover invalid amounts
docs: document local setup
```

No subir contraseñas, tokens, archivos de configuración con credenciales ni información financiera personal real. Usar datos ficticios en ejemplos y capturas.

## 7. Empleabilidad en paralelo

- [ ] Mantener un CV enfocado en Java Junior / Full Stack Junior.
- [ ] Actualizar perfil de GitHub con repositorios relevantes y README claros.
- [ ] Registrar vacantes y requisitos repetidos.
- [ ] Comenzar postulaciones desde la segunda semana, sin esperar el día 44.
- [ ] Practicar explicaciones de proyectos y conceptos técnicos en español e inglés.
- [ ] Realizar al menos una simulación de entrevista en la etapa final.

**Métricas semanales:** horas enfocadas, ejercicios resueltos sin ayuda, funcionalidades terminadas, pruebas que pasan, temas que puedo explicar, postulaciones relevantes y aprendizajes pendientes. No medir el progreso solo por número de commits.

## 8. Seguimiento semanal

| Semana | Meta principal | Estado | Evidencia |
|---|---|---|---|
| 1 | Fundamentos Java + consola | ⬜ Pendiente | Enlace a código/commits |
| 2 | Java intermedio + calidad | ⬜ Pendiente | Enlace a refactorización/tests |
| 3 | SQL + API REST | ⬜ Pendiente | Enlace a endpoints/README |
| 4 | Pruebas + seguridad + resiliencia | ⬜ Pendiente | Enlace a tests y documentación |
| 5 | Angular + integración | ⬜ Pendiente | Capturas/demo |
| 6 (parcial) | CI/CD + despliegue | ⬜ Pendiente | Workflow y demo |
| Cierre | Entrevistas + portafolio | ⬜ Pendiente | Simulacro y checklist final |

Al finalizar cada semana, completar:

```text
Semana:
Qué aprendí:
Qué construí:
Qué puedo explicar sin consultar:
Qué errores resolví:
Qué pruebas ejecuté:
Qué publiqué en GitHub:
A qué vacantes postulé:
Qué debo reforzar la próxima semana:
```

## 9. Principios del proceso

1. **Construir más de lo que consumo:** cada concepto debe terminar en código propio.
2. **Aprender, no copiar:** usar documentación y preguntas orientadoras antes que soluciones completas.
3. **Simplicidad antes que complejidad:** aplicar KISS y YAGNI de forma consciente.
4. **Calidad incremental:** hacer funcionar, limpiar y robustecer el código.
5. **Consistencia sostenible:** priorizar continuidad, sueño, descansos y recuperación.
6. **Evidencia sobre sensación:** medir lo que resuelvo, construyo y explico.
7. **Empleabilidad desde el inicio:** practicar comunicación técnica y postular en paralelo.

---

**Primer paso:** crear el proyecto Java `PersonalFinanceManager`, resolver el cálculo inicial de ingresos/gastos/ahorro, inicializar Git, añadir `.gitignore`, escribir el primer commit y subirlo a GitHub.
