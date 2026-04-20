# Gueut GUI API - Système de Gestion d'Élevage

Une plateforme complète et production-ready pour la gestion d'animaux d'élevage avec architecture hexagonale, multi-tenancy et marketplace intégrée.

## 🏗️ Architecture

### Structure modulaire

```
gueut-gui-api/
├── gueut-core-domain/           # Domain layer (pur, sans dépendances)
│   ├── shared/                  # Value Objects et Entités de base
│   ├── livestock/               # Agrégat Animal
│   ├── marketplace/             # Agrégat Listing
│   └── breeder/                 # Agrégat Breeder
├── gueut-application/           # Application layer (Use Cases)
│   ├── ports/                   # Interfaces (Inbound/Outbound)
│   ├── usecases/                # Tous les cas d'usage métier
├── gueut-infrastructure/        # Infrastructure layer
│   ├── persistence/             # Adaptateurs JPA, repositories
│   ├── security/                # Intégration Keycloak
│   └── document/                # Génération PDF
├── gueut-adapters/              # Adapters layer (REST controllers)
│   ├── rest/                    # Contrôleurs HTTP
│   └── dto/                     # DTOs et mappers
└── gueut-boot/                  # Spring Boot application
    ├── config/                  # Configurations
    └── resources/               # Propriétés, migrations
```

### Principes architecturaux

- **Hexagonal Architecture** : Séparation claire entre métier et infrastructure
- **Domain-Driven Design (DDD)** : Langage ubiquitaire, agrégats, value objects
- **Multi-tenancy** : Isolation complète des données par tenant
- **Sécurité** : Authentification/autorisation via Keycloak + JWT
- **CQRS-Ready** : Architecture préparée pour future scalabilité

## 🔐 Sécurité

### Keycloak Integration

- JWT Token-based authentication
- Multi-tenant isolation at database level
- Role-based access control (RBAC)
- OAuth2 Resource Server

### Isolat ion tenant

Chaque entité inclut un `tenantId` qui garantit:
- Les données d'un tenant ne sont jamais accessibles par un autre
- Requêtes de base de données filtrées par tenant
- Contexte de sécurité extracting automatiquement le tenant

## 📦 Dépendances principales

- **Java 21**
- **Spring Boot 4.1.0**
- **PostgreSQL**
- **Keycloak 24.0.0**
- **iText 8.0.0** (génération PDF)
- **MapStruct 1.5.5** (mapping DTO <-> Domain)
- **Lombok 1.18.30** (boilerplate reduction)

## 🚀 Démarrage rapide

### Prérequis

- Docker & Docker Compose
- Maven 3.9+
- Java 21+

### Lancement

```bash
# 1. Construire le projet
mvn clean package

# 2. Lancer le stack complet (PostgreSQL, Keycloak, Backend)
docker-compose up -d

# 3. Vérifier les services
curl http://localhost:8081/actuator/health  # Backend
curl http://localhost:8080                  # Keycloak (Admin)
```

### URLs importantes

- **API Backend**: http://localhost:8081
- **Keycloak Admin**: http://localhost:8080 (admin/admin)
- **PostgreSQL**: localhost:5432 (gueut_user/gueut_password)

## 📚 API Endpoints

### Animaux

```bash
# Créer un animal
POST /api/v1/animals
{
  "name": "Bélier Jean",
  "gender": "MALE",
  "type": "SHEEP",
  "breed": "Mérinos",
  "color": "Blanc",
  "birthDate": "2020-05-15T00:00:00",
  "fatherId": "father-id",
  "motherId": "mother-id"
}

# Récupérer un animal
GET /api/v1/animals/{animalId}

# Lister tous les animaux du tenant
GET /api/v1/animals

# Mettre à jour un animal
PUT /api/v1/animals/{animalId}
{
  "name": "Nouveau nom",
  "color": "Gris"
}
```

### Annonces (Marketplace)

```bash
# Créer une annonce
POST /api/v1/listings
{
  "animalId": "animal-id",
  "title": "Magnifique bélier à vendre",
  "description": "Animal de race Mérinos...",
  "price": 500.00
}

# Publier une annonce
PUT /api/v1/listings/{listingId}/publish

# Marquer comme vendu
PUT /api/v1/listings/{listingId}/sold
```

### Documents PDF

```bash
# Générer certificat de naissance
GET /api/v1/animals/{animalId}/certificate

# Générer fiche animal
GET /api/v1/animals/{animalId}/sheet

# Générer rapport généalogique
GET /api/v1/animals/{animalId}/pedigree
```

## 🏛️ Domaine métier

### Agrégats

#### Animal
- Propriétés: nom, sexe, couleur, race, type, date de naissance
- Généalogie: père, mère
- Statut: ACTIVE, FOR_SALE, SOLD, DECEASED
- Métier: changement de nom, mise en vente, marquage vendu

#### Listing (Annonce)
- Propriétés: titre, description, prix
- Statut: DRAFT, ACTIVE, SOLD, CANCELLED
- Métier: publication, marquage vendu, annulation
- Validation: seuls les éleveurs vérifiés peuvent publier

#### Breeder (Éleveur)
- Propriétés: email, nom, localisation, numéro d'enregistrement
- Statut: ACTIVE, SUSPENDED, DELETED
- Métier: vérification, suspension, activation
- Validation: email unique par tenant

## 🗄️ Modèle de données

### Animals Table
```sql
- id (PK)
- tenant_id (Isolation)
- owner_id (FK Breeder)
- name, gender, color, breed, type
- birth_date
- father_id, mother_id (Pedigree)
- status
- created_at, updated_at
```

### Breeders Table
```sql
- id (PK)
- tenant_id (Isolation)
- keycloak_id (FK Keycloak)
- email, name, location, registration_number
- status, verified
- created_at, updated_at
```

### Listings Table
```sql
- id (PK)
- tenant_id (Isolation)
- breeder_id (FK Breeder)
- animal_id (FK Animal)
- title, description, price
- status
- created_at, published_at, sold_at, updated_at
```

## 🧪 Testing

```bash
# Tests unitaires du domaine
mvn test -pl gueut-core-domain

# Tests d'intégration
mvn test -pl gueut-infrastructure

# Tests complets
mvn test
```

## 📋 Cas d'usage implémentés

### Animaux
- ✅ CreateAnimal - Créer un nouvel animal
- ✅ GetAnimal - Récupérer un animal
- ✅ ListAnimalsByTenant - Lister tous les animaux
- ✅ UpdateAnimal - Mettre à jour les informations

### Annonces
- ✅ CreateListing - Créer une annonce (brouillon)
- ✅ PublishListing - Publier une annonce
- (À venir) CancelListing - Annuler une annonce

### Documents
- ✅ GenerateAnimalCertificate - Certificat de naissance
- (À venir) GenerateAnimalSheet - Fiche complète
- (À venir) GeneratePedigreeReport - Rapport généalogique

## 🔄 Extensibilité

### Ajouter un nouveau type d'animal

1. Étendre `AnimalType` enum:
```java
public static final AnimalType HORSE = new AnimalType("HORSE");
```

2. Mettre à jour la migration Flyway
3. Le reste fonctionne automatiquement (DDD)

### Ajouter un nouveau cas d'usage

1. Créer une classe `XxxUseCase` dans `gueut-application`
2. Injecter les ports requis
3. Implémenter la logique métier
4. Créer le contrôleur correspondant
5. Ajouter le bean dans `UseCaseConfiguration`

## 🚀 Prochaines étapes

- [ ] Intégration Admin API Keycloak pour gestion utilisateurs
- [ ] CQRS avec Event Sourcing pour audit complet
- [ ] Cache Redis pour optimisation
- [ ] Graphical QL pour requêtes flexibles
- [ ] Tests d'intégration E2E
- [ ] Documentation OpenAPI/Swagger
- [ ] Métriques Prometheus
- [ ] Observabilité ELK Stack

## 📖 Ressources

- [Domain-Driven Design](https://www.domainlanguage.com/ddd/)
- [Hexagonal Architecture](https://en.wikipedia.org/wiki/Hexagonal_architecture)
- [Keycloak Documentation](https://www.keycloak.org/documentation)
- [Spring Security & OAuth2](https://spring.io/projects/spring-security)

## 📝 License

À définir

## 👥 Contribution

(À définir)
