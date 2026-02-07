<img src="https://docencia.xaviersastre.cat/Moduls/DWES/img/Spring_Boot_Documentation_Header_1200x200px_with_Xavier_Sastre_Mug_and_Logo_ajustat.png" alt="drawing"/>


[![A desenvolupar amb Spring-Boot](https://img.shields.io/badge/A%20desenvolupar%20amb-SpringBoot-green?&logo=springboot&logoColor=white)](https://github.com/xsastre)
[![Preparat al gener-2026](https://img.shields.io/badge/Preparat%20al-gener--2026-yellow)](https://github.com/xsastre)
[![per en](https://img.shields.io/badge/per%20en-xsastre-red)](https://github.com/xsastre)

# Activitat: Ampliació del Servidor JWT amb Noves Funcionalitats

## 📋 Descripció de l'activitat

En aquesta activitat haureu d'ampliar el projecte **DWES2526ServidorJWT** afegint noves funcionalitats al servidor d'autenticació JWT. L'objectiu és practicar la creació de nous endpoints REST, serveis, models de dades (entitats JPA), DTOs i repositoris seguint les millors pràctiques de Spring Boot.

## 🎯 Objectius d'aprenentatge

- Comprendre l'arquitectura en capes d'una aplicació Spring Boot
- Crear nous models de dades i relacions entre entitats JPA
- Implementar nous repositoris per a l'accés a dades
- Desenvolupar nous serveis amb lògica de negoci
- Dissenyar i crear nous DTOs per a la transferència de dades
- Implementar nous endpoints REST amb seguretat JWT
- Gestionar correctament les excepcions i validacions
- Treballar amb Git i GitHub (fork, commits, release)

## ⚠️ IMPORTANT: Desenvolupament i Correcció amb Codespaces

**La pràctica es corregirà utilitzant un GitHub Codespace vinculat a aquest repositori (al vostre repositori).**

Per aquest motiu, és **altament recomanable** que desenvolupeu i proveu la vostra solució en un Codespace per assegurar-vos que tot funciona correctament en l'entorn de correcció.

2. **El Codespace s'iniciarà automàticament amb:**
   - Java 17 preinstal·lat
   - Maven configurat
   - Extensions de VS Code per a Java i Spring Boot
   - Port 8080 forwarded automàticament

3. **Executar l'aplicació al Codespace:**
   ```bash
   mvn spring-boot:run
   ```

4. **Accedir a l'aplicació:**
   - VS Code mostrarà un missatge indicant que el port 8080 està disponible
   - Feu clic a **"Open in Browser"** per accedir a l'aplicació

## 🚀 Funcionalitats a implementar

Haureu d'afegir **com a mínim dues** de les següents funcionalitats (podeu fer-ne més per millorar la nota):

### Opció 1: Sistema de Tasques (Tasks)

Implementar un sistema de gestió de tasques associades als usuaris.

**Model Task:**
- `id` (Long, clau primària)
- `title` (String, obligatori)
- `description` (String, opcional)
- `completed` (Boolean, per defecte false)
- `priority` (String: LOW, MEDIUM, HIGH)
- `dueDate` (LocalDateTime, opcional)
- `createdAt` (LocalDateTime)
- `updatedAt` (LocalDateTime)
- `user` (Relació ManyToOne amb User)

**Endpoints a crear:**
- `POST /api/tasks` - Crear una nova tasca
- `GET /api/tasks` - Obtenir totes les tasques de l'usuari autenticat
- `GET /api/tasks/{id}` - Obtenir una tasca concreta
- `PUT /api/tasks/{id}` - Actualitzar una tasca
- `DELETE /api/tasks/{id}` - Eliminar una tasca
- `PATCH /api/tasks/{id}/complete` - Marcar una tasca com a completada

**DTOs necessaris:**
- `TaskRequest` (per crear/actualitzar)
- `TaskResponse` (per retornar dades)

### Opció 2: Sistema de Perfils d'Usuari (User Profiles)

Ampliar el model d'usuari amb informació de perfil.

**Model UserProfile:**
- `id` (Long, clau primària)
- `firstName` (String)
- `lastName` (String)
- `phoneNumber` (String)
- `address` (String)
- `city` (String)
- `country` (String)
- `bio` (String, text llarg)
- `avatar` (String, URL)
- `birthDate` (LocalDate)
- `user` (Relació OneToOne amb User)

**Endpoints a crear:**
- `POST /api/profile` - Crear perfil de l'usuari autenticat
- `GET /api/profile` - Obtenir el perfil de l'usuari autenticat
- `PUT /api/profile` - Actualitzar el perfil
- `DELETE /api/profile` - Eliminar el perfil
- `GET /api/users/{id}/profile` - Obtenir el perfil d'un altre usuari (públic)

**DTOs necessaris:**
- `ProfileRequest` (per crear/actualitzar)
- `ProfileResponse` (per retornar dades)

### Opció 3: Sistema de Notes (Notes)

Implementar un sistema de notes privades per als usuaris.

**Model Note:**
- `id` (Long, clau primària)
- `title` (String, obligatori)
- `content` (String, text llarg, obligatori)
- `category` (String: PERSONAL, WORK, STUDY, OTHER)
- `tags` (String, separades per comes)
- `favorite` (Boolean, per defecte false)
- `createdAt` (LocalDateTime)
- `updatedAt` (LocalDateTime)
- `user` (Relació ManyToOne amb User)

**Endpoints a crear:**
- `POST /api/notes` - Crear una nova nota
- `GET /api/notes` - Obtenir totes les notes de l'usuari (amb paginació opcional)
- `GET /api/notes/{id}` - Obtenir una nota concreta
- `PUT /api/notes/{id}` - Actualitzar una nota
- `DELETE /api/notes/{id}` - Eliminar una nota
- `GET /api/notes/favorites` - Obtenir només les notes favorites
- `GET /api/notes/category/{category}` - Filtrar per categoria

**DTOs necessaris:**
- `NoteRequest` (per crear/actualitzar)
- `NoteResponse` (per retornar dades)

### Opció 4: Sistema de Comentaris (Comments)

Afegir un sistema de comentaris on els usuaris puguin comentar en recursos genèrics.

**Model Comment:**
- `id` (Long, clau primària)
- `content` (String, obligatori)
- `edited` (Boolean, per defecte false)
- `createdAt` (LocalDateTime)
- `updatedAt` (LocalDateTime)
- `user` (Relació ManyToOne amb User)
- `resourceType` (String: USER, POST, etc.)
- `resourceId` (Long)

**Endpoints a crear:**
- `POST /api/comments` - Crear un nou comentari
- `GET /api/comments/resource/{type}/{id}` - Obtenir comentaris d'un recurs
- `GET /api/comments/user/{userId}` - Obtenir comentaris d'un usuari
- `PUT /api/comments/{id}` - Editar un comentari
- `DELETE /api/comments/{id}` - Eliminar un comentari

**DTOs necessaris:**
- `CommentRequest` (per crear/actualitzar)
- `CommentResponse` (per retornar dades)

## 📝 Requisits tècnics

### Estructura del projecte

Tots els components nous han de seguir l'estructura existent:

```
src/main/java/cat/xaviersastre/jwtserver/
├── controller/         # Nous controllers REST
│   └── TaskController.java (exemple)
├── dto/                # Nous DTOs
│   ├── TaskRequest.java
│   └── TaskResponse.java
├── model/              # Noves entitats JPA
│   └── Task.java
├── repository/         # Nous repositoris
│   └── TaskRepository.java
├── service/            # Nous serveis
│   └── TaskService.java
└── security/           # NO cal modificar
```

### Models (Entitats JPA)

- Totes les entitats han d'estar anotades correctament (`@Entity`, `@Table`, `@Id`, etc.)
- Han d'incloure les relacions adequades amb `User` (`@ManyToOne`, `@OneToOne`, etc.)
- Han d'implementar `@PrePersist` i `@PreUpdate` per gestionar dates
- Utilitzar Lombok (`@Data`, `@NoArgsConstructor`, `@AllArgsConstructor`)

### DTOs (Data Transfer Objects)

- **Request DTOs**: Han d'incloure validacions amb anotacions de Jakarta Validation:
  - `@NotBlank`, `@NotNull`, `@Size`, `@Email`, `@Pattern`, etc.
- **Response DTOs**: No han de retornar informació sensible
- Han de ser classes Java estàndard (POJOs) amb Lombok

### Repositoris

- Han d'extendre `JpaRepository<Entity, Long>`
- Afegir consultes personalitzades si cal (`findBy...`, `existsBy...`)
- Anotar amb `@Repository`

### Serveis

- Han de contenir tota la lògica de negoci
- Han de validar les dades rebudes
- Han de gestionar les relacions amb l'usuari autenticat
- Han de llançar excepcions adequades (`RuntimeException` amb missatges clars)
- Anotar amb `@Service` i utilitzar `@RequiredArgsConstructor`

### Controllers

- Han de definir el `@RequestMapping` adequat
- Utilitzar les anotacions correctes: `@GetMapping`, `@PostMapping`, `@PutMapping`, `@DeleteMapping`, `@PatchMapping`
- Validar els `@RequestBody` amb `@Valid`
- Retornar `ResponseEntity<T>` amb els codis HTTP adequats
- Gestionar les excepcions amb blocs try-catch
- Anotar amb `@RestController` i utilitzar `@RequiredArgsConstructor`

### Seguretat

- **TOTS** els nous endpoints han d'estar protegits amb JWT (excepte si l'enunciat ho indica explícitament)
- Els endpoints han d'accedir a l'usuari autenticat mitjançant `SecurityContextHolder`:
  ```java
  Authentication auth = SecurityContextHolder.getContext().getAuthentication();
  String username = auth.getName();
  ```
- Assegurar que els usuaris només puguin accedir/modificar les seves pròpies dades

## 📚 Documentació requerida

Haureu d'actualitzar el fitxer `README.md` amb:

1. **Descripció de les noves funcionalitats** afegides
2. **Nous endpoints** amb exemples de peticions `curl`:
   - Petició (headers, body)
   - Resposta esperada
3. **Nous models** creats amb descripció dels camps
4. **Estructura del projecte actualitzada**

### Exemple de documentació:

```markdown
## Noves Funcionalitats

### Sistema de Tasques

Permet als usuaris gestionar les seves tasques personals.

#### Endpoints de Tasques

##### Crear una nova tasca
\```bash
POST /api/tasks
Authorization: Bearer <token>
Content-Type: application/json

{
  "title": "Completar activitat JWT",
  "description": "Implementar el sistema de tasques",
  "priority": "HIGH",
  "dueDate": "2026-02-15T18:00:00"
}
\```

**Resposta:**
\```json
{
  "id": 1,
  "title": "Completar activitat JWT",
  "description": "Implementar el sistema de tasques",
  "completed": false,
  "priority": "HIGH",
  "dueDate": "2026-02-15T18:00:00",
  "createdAt": "2026-01-26T10:30:00"
}
\```
```

## 🌟 VOLUNTARI: Documentació amb Swagger/OpenAPI (+2 punts)

Si voleu sumar **2 punts addicionals**, podeu implementar documentació automàtica de l'API utilitzant **Swagger/OpenAPI**.

### Requisits per obtenir els 2 punts:

1. **Afegir la dependència de Springdoc OpenAPI** al `pom.xml`:
   ```xml
   <dependency>
       <groupId>org.springdoc</groupId>
       <artifactId>springdoc-openapi-starter-webmvc-ui</artifactId>
       <version>2.2.0</version>
   </dependency>
   ```

2. **Configurar Swagger** perquè funcioni amb JWT:
   - Crear una classe de configuració `OpenApiConfig.java` al package `config`
   - Configurar el SecurityScheme per Bearer JWT
   - Definir la informació general de l'API (títol, descripció, versió, contacte)

3. **Documentar TOTS els endpoints** (originals i nous) amb anotacions:
   - `@Operation` - Descripció de l'operació
   - `@ApiResponse` - Respostes possibles (200, 400, 401, 404, etc.)
   - `@Parameter` - Descripció dels paràmetres
   - `@Schema` - Descripció dels camps dels DTOs

4. **Documentar tots els models i DTOs** amb anotacions:
   - `@Schema` a nivell de classe i de camp
   - Incloure `description`, `example`, `required`

5. **Verificar que Swagger UI funciona correctament:**
   - Accessible a: `http://localhost:8080/swagger-ui.html`
   - Tots els endpoints visibles i documentats
   - Es pot provar l'autenticació JWT des de Swagger UI
   - Es poden executar peticions directament des de la interfície

### Exemple de documentació amb Swagger:

```java
@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
@Tag(name = "Tasks", description = "API per a la gestió de tasques")
public class TaskController {
    
    private final TaskService taskService;
    
    @Operation(
        summary = "Crear una nova tasca",
        description = "Crea una nova tasca per a l'usuari autenticat",
        security = @SecurityRequirement(name = "bearerAuth")
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Tasca creada correctament",
            content = @Content(schema = @Schema(implementation = TaskResponse.class))),
        @ApiResponse(responseCode = "400", description = "Dades invàlides"),
        @ApiResponse(responseCode = "401", description = "No autenticat")
    })
    @PostMapping
    public ResponseEntity<TaskResponse> createTask(
            @Valid @RequestBody 
            @Parameter(description = "Dades de la nova tasca") 
            TaskRequest request) {
        // ...
    }
}
```

```java
@Data
@Schema(description = "Petició per crear o actualitzar una tasca")
public class TaskRequest {
    
    @NotBlank(message = "El títol és obligatori")
    @Size(min = 3, max = 100, message = "El títol ha de tenir entre 3 i 100 caràcters")
    @Schema(description = "Títol de la tasca", example = "Completar activitat JWT", required = true)
    private String title;
    
    @Size(max = 500, message = "La descripció no pot superar els 500 caràcters")
    @Schema(description = "Descripció detallada de la tasca", example = "Implementar endpoints REST", required = false)
    private String description;
    
    @Schema(description = "Prioritat de la tasca", example = "HIGH", allowableValues = {"LOW", "MEDIUM", "HIGH"})
    private String priority;
    
    @Schema(description = "Data límit per completar la tasca", example = "2026-02-15T18:00:00")
    private LocalDateTime dueDate;
}
```

### Configuració exemple per a Swagger amb JWT:

```java
package cat.xaviersastre.jwtserver.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {
    
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("API Servidor JWT")
                        .version("1.0")
                        .description("API REST per a autenticació JWT i gestió d'usuaris amb funcionalitats ampliades")
                        .contact(new Contact()
                                .name("El vostre nom")
                                .email("el_vostre_email@example.com")))
                .components(new Components()
                        .addSecuritySchemes("bearerAuth",
                                new SecurityScheme()
                                        .type(SecurityScheme.Type.HTTP)
                                        .scheme("bearer")
                                        .bearerFormat("JWT")
                                        .description("Introduïu el token JWT (Bearer token)")));
    }
}
```

### Com utilitzar Swagger UI per provar l'API:

1. **Iniciar l'aplicació** i accedir a: `http://localhost:8080/swagger-ui.html`
2. **Autenticar-se:**
   - Fer login amb POST `/api/auth/login` per obtenir el token
   - Copiar el token de la resposta
   - Clicar al botó **"Authorize"** a la part superior dreta
   - Introduir el token (només el valor, sense "Bearer")
   - Clicar **"Authorize"** i després **"Close"**
3. **Provar els endpoints:** Ara podeu executar qualsevol endpoint protegit directament des de Swagger UI

### Actualitzar el README amb Swagger:

```markdown
## Documentació de l'API amb Swagger

Aquest projecte inclou documentació automàtica de l'API utilitzant Swagger/OpenAPI.

### Accedir a Swagger UI

Un cop l'aplicació estigui en execució, podeu accedir a la documentació interactiva a:

**http://localhost:8080/swagger-ui.html**

### Característiques de Swagger UI

- 📖 Documentació completa de tots els endpoints
- 🔐 Suport per autenticació JWT
- 🧪 Proves interactives dels endpoints
- 📋 Esquemes de tots els models i DTOs
- ✅ Validacions i restriccions visibles

### Com utilitzar Swagger UI

1. Accedir a la URL de Swagger UI
2. Executar POST `/api/auth/login` per obtenir un token
3. Clicar el botó "Authorize" i introduir el token
4. Provar qualsevol endpoint directament des de la interfície
```

**Nota:** La implementació de Swagger és completament **VOLUNTÀRIA**, però molt recomanada per facilitar la prova i documentació de l'API.

## ✅ Criteris d'avaluació

| Criteri | Puntuació |
|---------|-----------|
| **Models correctament definits** (anotacions JPA, relacions, Lombok) | 2 punts |
| **Repositoris funcionals** amb consultes adequades | 1 punt |
| **DTOs ben dissenyats** amb validacions correctes | 1.5 punts |
| **Serveis amb lògica de negoci** completa i gestió d'excepcions | 2 punts |
| **Controllers REST funcionals** amb codis HTTP adequats | 1.5 punts |
| **Seguretat JWT correctament aplicada** | 1 punt |
| **Documentació actualitzada** al README amb exemples | 0.5 punts |
| **Codi net i seguint convencions** (nomenclatura, organització) | 0.5 punts |
| **TOTAL** | **10 punts** |

**Puntuació extra:**
- +2 punts: **Documentació amb Swagger/OpenAPI** (completa i funcional)
- +1 punt: Implementar més de 2 funcionalitats
- +0.5 punts: Afegir paginació als endpoints de llista
- +0.5 punts: Afegir tests unitaris

**Puntuació màxima possible:** 14 punts (la nota es limitarà a 10)

## 📤 Entrega

L'entrega s'ha de fer mitjançant una **GitHub Release** al vostre repositori:

### Passos per crear la release:

1. **Assegureu-vos que tots els canvis estan commits i push al vostre fork:**
   ```bash
   git add .
   git commit -m "Afegit sistema de tasques i notes"
   git push origin main
   ```

2. **Aneu al vostre repositori a GitHub** (el vostre fork)

3. **Creeu una nova Release:**
   - Aneu a la pestanya **"Releases"**
   - Feu clic a **"Create a new release"**
   - **Tag version**: `v1.0.0` (o la versió que correspongui)
   - **Release title**: `Ampliació servidor JWT - [El vostre nom]`
   - **Description**: Descriure breument les funcionalitats implementades
   - Feu clic a **"Publish release"**

4. **Compartiu l'enllaç de la release:**
   - Copieu l'URL de la release (exemple: `https://github.com/EL_TEU_USUARI/DWES2526ServidorJWT/releases/tag/v1.0.0`)
   - Envieu aquest enllaç com a entrega de l'activitat (al Google Classroom)
   - Marcau l'activitat com a completa

### Exemple de descripció de la release:

```markdown
## Funcionalitats implementades

- ✅ Sistema de Tasques (Tasks)
  - CRUD complet de tasques
  - Filtratge per estat de completat
  - Assignació de prioritats
  
- ✅ Sistema de Notes (Notes)
  - CRUD complet de notes
  - Categories i etiquetes
  - Marcatge de favorites
  - Filtratge per categoria

- ✅ Documentació amb Swagger/OpenAPI
  - Tots els endpoints documentats
  - Proves interactives amb JWT
  - Accessible a /swagger-ui.html

## Tecnologies utilitzades

- Spring Boot 3.1.5
- Spring Data JPA
- JWT amb jjwt 0.11.5
- SQLite Database
- Lombok
- Springdoc OpenAPI 2.2.0

## Com provar-ho

### Opció 1: Amb Codespace (recomanat)
1. Obrir el repositori amb Codespace
2. Executar `mvn spring-boot:run`
3. Accedir a Swagger UI al port forwardat

### Opció 2: Localment
1. Clonar el repositori
2. Executar `mvn spring-boot:run`
3. Accedir a http://localhost:8080/swagger-ui.html
```

## 🕐 Data límit d'entrega

**Inicialment dia 4 de febrer de 2026**
Si hi hagués qualsevol canvi de data, aquesta s'actualitzarà al Google Classroom i Github Classroom

## ❓ Preguntes freqüents

**P: Puc utilitzar PostgreSQL en lloc de SQLite?**  
R: Sí, podeu activar el perfil `postgres` tal com s'indica al README original.

**P: He d'implementar tests?**  
R: No és obligatori, però suma punts extra.

**P: Puc modificar els models existents (User)?**  
R: Sí, podeu afegir nous camps o relacions si és necessari per a la vostra funcionalitat.

**P: Com obtinc l'usuari autenticat als meus serveis?**  
R: Utilitzeu `SecurityContextHolder.getContext().getAuthentication().getName()` per obtenir el username.

**P: Què faig si trobo errors al projecte original?**  
R: Podeu corregir-los al vostre repositori i MOLT IMPORTANT : documentar-ho a la release.

**P: És obligatori fer servir Codespaces?**  
R: No és obligatori, però és altament recomanable ja que la correcció es farà amb Codespaces. Això garanteix que el vostre projecte funcioni correctament a l'entorn de correcció.

**P: Com puc provar que Swagger funciona correctament?**  
R: Accediu a `/swagger-ui.html` i verifiqueu que:
- Tots els endpoints són visibles
- Les descripcions són clares i completes
- Podeu autenticar-vos amb JWT
- Podeu executar peticions des de la interfície

**P: Què passa si el meu Codespace s'atura?**  
R: Els Codespaces es guarden automàticament. Podeu reprendre la feina des d'on la vau deixar. Només cal tornar a iniciar el Codespace des de GitHub.

## 📖 Recursos útils

- [Documentació oficial de Spring Boot](https://spring.io/projects/spring-boot)
- [Documentació de Spring Data JPA](https://spring.io/projects/spring-data-jpa)
- [Guia de JWT amb Spring Security](https://jwt.io/introduction)
- [Jakarta Validation (Bean Validation)](https://beanvalidation.org/)
- [Lombok Documentation](https://projectlombok.org/)
- [Springdoc OpenAPI Documentation](https://springdoc.org/)
- [GitHub Codespaces Documentation](https://docs.github.com/en/codespaces)

---

