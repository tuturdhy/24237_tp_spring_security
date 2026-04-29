###### TP1-SPRINGBOOT ######

# Différence entre @RestController et @Controller ?

@Controller → retourne une vue (HTML)

@RestController → retourne du JSON (API REST)
→ @RestController = @Controller + @ResponseBody

# Pourquoi utiliser un DTO ?
Pour transférer les données sans exposer directement les entités base de données → sécurité + contrôle + code propre.

# Rôle de @Transactional ?
Gère les transactions : tout réussit ou tout échoue (rollback).

# Différence entre findById() et getById() ?

findById() → retourne Optional + sécurisé (vérifie l’existence)

getById() → risque d’erreur si l’objet n’existe pas
→ recommandé : findById()

# Pourquoi utiliser @Valid ?
Pour valider automatiquement les données reçues avec des règles comme @NotNull, @Email, @Size. Erreur = rejet automatique.