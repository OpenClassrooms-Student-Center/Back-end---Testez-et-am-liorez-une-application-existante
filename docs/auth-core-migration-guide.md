# Guide de migration vers le module `auth-core`

Objectif: reutiliser l'auth JWT dans un nouveau projet sans dupliquer la logique de token.

## Vue d'ensemble

Tu as maintenant un module partage: `auth-core/`.

Ce module couvre:
- generation de token JWT
- extraction du username
- validation du token
- chargement automatique de la config Spring (`jwt.secret`, `jwt.expiration-millis`)

Ce module ne couvre pas encore:
- endpoint `/api/login` et `/api/register`
- `UserDetailsService` (depend de ton schema utilisateur)
- `SecurityFilterChain` (regles d'acces specifiques a chaque app)

## Pourquoi c'est pro

- Tu evites le copier-coller de la logique JWT.
- Tu corriges une faille une seule fois dans `auth-core`.
- Tu peux versionner le module (`1.0.0`, `1.1.0`, etc.).

## Etapes de migration dans un nouveau projet

1. Installer la librairie localement:

```powershell
mvn -f auth-core/pom.xml clean install
```

2. Ajouter la dependance dans le `pom.xml` du nouveau projet:

```xml
<dependency>
  <groupId>com.openclassrooms</groupId>
  <artifactId>auth-core</artifactId>
  <version>1.0.0-SNAPSHOT</version>
</dependency>
```

3. Ajouter la configuration dans `application.yml`:

```yaml
jwt:
  secret: "une-cle-secrete-longue-au-moins-32-bytes"
  expiration-millis: 86400000
```

4. Utiliser `JwtService` dans ton service de login:

```java
import com.openclassrooms.authcore.jwt.JwtService;

@Service
@RequiredArgsConstructor
public class UserService {
    private final JwtService jwtService;

    public String login(UserDetails userDetails) {
        return jwtService.generateToken(userDetails);
    }
}
```

5. Conserver dans l'application:
- `JwtAuthenticationFilter`
- `SecurityFilterChain`
- `UserDetailsService`

Ces elements restent applicatifs parce qu'ils dependent de ton domaine (roles, routes publiques, repository user).

## Plan d'evolution (niveau senior)

- V1 (fait): extraire `JwtService` dans `auth-core`
- V2: extraire un filtre JWT generic dans un module `auth-security`
- V3: publier sur un registry interne (Nexus/GitHub Packages)
- V4: ajouter refresh token et rotation de cle

## Checklist de validation

- [ ] Le module `auth-core` passe ses tests
- [ ] Le nouveau projet compile avec la dependance `auth-core`
- [ ] `/api/login` retourne un token valide
- [ ] Une route protegee refuse l'acces sans token
- [ ] Une route protegee accepte un token valide

