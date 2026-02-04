C'est parti. Voici la version complète et définitive de votre fichier `CONCEPTION.md`.

Elle regroupe **tout** ce que nous avons décidé : l'architecture technique, le format JSON standard, la structure de la base de données (actuelle et future), ainsi que les règles de sécurité.

Copiez ce bloc entier pour remplacer le contenu de votre fichier actuel.

---

```markdown
# PROJET MINIMARKET - DOCUMENT DE CONCEPTION GLOBALE

## 1. Stack Technique
- **Backend :** Spring Boot 3.x (Java 17 ou 21)
- **Base de données :** MySQL 8
- **Sécurité :** Spring Security 6 + JWT (JSON Web Token) + BCrypt
- **Frontend Web :** Angular (Latest)
- **Frontend Mobile :** Flutter (Latest)
- **Outils :** Docker Compose (BDD), Swagger/OpenAPI, Project IDX
- **Architecture :** Monolithe Modulaire (Package by Layer)

---

## 2. Standards de Développement

### A. Format de Réponse API (Strict)
Toutes les réponses HTTP (Succès ET Erreurs) doivent suivre ce format JSON :
```json
{
  "code": 200,          // Code HTTP (200, 400, 401, 403, 404, 500)
  "status": "Success",  // Message lisible ("Produit ajouté", "Stock insuffisant")
  "data": { ... }       // L'objet demandé (peut être null en cas d'erreur)
}

```

### B. Authentification & Sécurité

* **Méthode :** Stateless (Pas de session serveur).
* **Token :** JWT (Bearer Token) envoyé dans le Header `Authorization`.
* **Mots de passe :** Toujours cryptés avec BCrypt avant insertion.
* **Rôles :**
* `CLIENT` : Peut voir le catalogue, gérer son panier, commander.
* `ADMIN` : Accès total (Utilisateurs, Magasins, Produits).
* `CAISSIER` : Peut valider les commandes en magasin et voir le stock local.
* `LIVREUR` : Peut voir les commandes à livrer et changer leur statut.



---

## 3. Architecture de la Base de Données (MCD)

### Module Utilisateurs (Security)

* **Table `users` (AppUser) :**
* `email` (Unique, Login)
* `password` (Crypté)
* `role` (Enum)
* `address` (String simple pour V1)



### Module Catalogue (Global)

* **Table `category` :** Hiérarchie des produits (ex: Boissons, Laitages).
* **Table `product` :** Catalogue national.
* `sku` (Code barre unique)
* `price` (Prix de référence)
* `image_url`
* *Relation :* Un produit appartient à une catégorie.



### Module Magasins (Multi-Tenant)

* **Table `market` :** Les points de vente physiques (ex: Marjane Meknès).
* **Table `market_stock` :** Table de liaison (Pivot).
* *Relation :* Market (1) <-> (N) Stock (N) <-> (1) Product
* `quantity` : Stock réel dans CE magasin.
* `aisle_location` : Localisation (Rayon 4, Étagère B).



### Module Commandes (À venir)

* **Table `orders` :**
* `status` (PENDING, PREPARING, DELIVERED)
* `total_price`
* Liée à `User` (Client), `Market` (Magasin), `User` (Livreur).


* **Table `order_items` :** Détail des produits commandés.

---

## 4. Structure du Code Backend (Spring Boot)

```text
src/main/java/com/minimarket
├── config/             # GlobalExceptionHandler, SwaggerConfig
├── controller/         # Points d'entrée API (RestControllers)
├── dto/                # Objets de transfert (ApiResponse, LoginRequest)
├── model/              # Entités JPA (AppUser, Product, Market...)
├── repository/         # Interfaces d'accès BDD (JpaRepository)
├── security/           # Config JWT, Filters, UserDetails
└── service/            # Logique Métier (Validations, Calculs)

```

## 5. Règles API & Endpoints Clés

| Action | Méthode | Route | Accès |
| --- | --- | --- | --- |
| **Login** | POST | `/api/users/login` | Public |
| **Inscription** | POST | `/api/users/register` | Public |
| **Voir Produits** | GET | `/api/products` | Public |
| **Créer Produit** | POST | `/api/products` | ADMIN |
| **Voir Magasins** | GET | `/api/markets` | Public |
| **Ajout Stock** | POST | `/api/markets/stock` | ADMIN / CAISSIER |

```

```