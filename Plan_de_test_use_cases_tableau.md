# Plan de tests fonctionnels - Use cases en tableaux

## UC-01 - Consulter tous les parfums (`GET /api/parfums`)

| ID scenario | Type | Description | Entree / etapes | Resultat attendu |
|---|---|---|---|---|
| UC01-SN-01 | Nominal | Recuperer tous les parfums sans filtre | `GET /api/parfums` | `200 OK`, tableau JSON non vide, chaque item contient `id`, `reference`, `brand`, `basePrice`, `baseCurrency`, `stores` |
| UC01-SN-02 | Nominal | Verifier la structure complete de la reponse | `GET /api/parfums` | Tous les champs obligatoires sont presents et types conformes |
| UC01-SE-01 | Echec | Country code non supporte | `GET /api/parfums?countryCode=ZZ` | `400 Bad Request`, message d'erreur explicite |
| UC01-SE-02 | Echec | Service indisponible (panne backend/DB) | `GET /api/parfums` avec backend indisponible | `5xx`, erreur technique journalisee |
| UC01-SA-01 | Alternative | Filtrer par pays en majuscules | `GET /api/parfums?countryCode=MA` | `200 OK`, stores retournes limites au pays `MA`, devise `MAD` |
| UC01-SA-02 | Alternative | Filtrer par pays en minuscules | `GET /api/parfums?countryCode=ma` | `200 OK`, meme resultat fonctionnel que `MA` |
| UC01-SA-03 | Alternative | Filtrer par FR | `GET /api/parfums?countryCode=FR` | `200 OK`, stores FR uniquement, devise `EUR` |

## UC-02 - Consulter un parfum par ID (`GET /api/parfums/{id}`)

| ID scenario | Type | Description | Entree / etapes | Resultat attendu |
|---|---|---|---|---|
| UC02-SN-01 | Nominal | Recuperer un parfum existant | `GET /api/parfums/aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaaa` | `200 OK`, parfum `KTP-001`, marque `Kaoutar` |
| UC02-SN-02 | Nominal | Recuperer un parfum existant avec details stores | `GET /api/parfums/{id}` | Reponse contient `stores` et prix local par store |
| UC02-SE-01 | Echec | UUID inexistant | `GET /api/parfums/cccccccc-cccc-cccc-cccc-cccccccccccc` | `404 Not Found`, message `Perfume not found` |
| UC02-SE-02 | Echec | UUID mal forme | `GET /api/parfums/not-a-uuid` | `400 Bad Request` |
| UC02-SE-03 | Echec | Country code non supporte | `GET /api/parfums/{id}?countryCode=ZZ` | `400 Bad Request` |
| UC02-SE-04 | Echec | ID existant mais indisponible dans le pays filtre | `GET /api/parfums/aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaaa?countryCode=US` | `404 Not Found` |
| UC02-SA-01 | Alternative | Recuperer parfum par ID avec filtre pays valide | `GET /api/parfums/aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaaa?countryCode=MA` | `200 OK`, stores limites a `MA`, devise `MAD`, `localPrice=810.00` |
| UC02-SA-02 | Alternative | Recuperer parfum par ID avec filtre FR | `GET /api/parfums/{id}?countryCode=FR` | `200 OK`, devise `EUR` |

## UC-03 - Affichage prix selon devise pays

| ID scenario | Type | Description | Entree / etapes | Resultat attendu |
|---|---|---|---|---|
| UC03-SN-01 | Nominal | Conversion MAD correcte | Recuperer `KTP-001` en `MA` | `75.00 EUR x 10.80 = 810.00 MAD` |
| UC03-SN-02 | Nominal | Conversion USD correcte | Recuperer `KTP-002` en `US` | `95.50 EUR x 1.10 = 105.05 USD` |
| UC03-SE-01 | Echec | Devise/pays non definis | Requete avec pays inconnu | `400 Bad Request` |
| UC03-SA-01 | Alternative | Prix de base sans filtre pays | `GET /api/parfums` sans `countryCode` | `baseCurrency=EUR` et prix locaux par store |
| UC03-SA-02 | Alternative | Plusieurs stores pour un parfum | `GET /api/parfums/{id}` | Une ligne de prix local par store disponible |

## UC-04 - Acces documentation API (Swagger/OpenAPI)

| ID scenario | Type | Description | Entree / etapes | Resultat attendu |
|---|---|---|---|---|
| UC04-SN-01 | Nominal | Swagger UI accessible | Ouvrir `http://localhost:8080/swagger-ui/index.html` | UI chargee avec endpoints `parfums` |
| UC04-SN-02 | Nominal | OpenAPI JSON accessible | `GET /v3/api-docs` | `200 OK`, schema OpenAPI valide |
| UC04-SE-01 | Echec | URL Swagger incorrecte | Ouvrir `http://localhost:8080/swagger-ui.html` (si non mappee) | `404 Not Found` |
| UC04-SA-01 | Alternative | OpenAPI YAML accessible | `GET /v3/api-docs.yaml` | `200 OK` |

## Statuts d'execution (template)

| ID scenario | Statut | Build | Date execution | Testeur | Commentaire |
|---|---|---|---|---|---|
| UC01-SN-01 | Not Run | - | - | - | - |
| UC01-SE-01 | Not Run | - | - | - | - |
| UC02-SN-01 | Not Run | - | - | - | - |
| UC02-SE-01 | Not Run | - | - | - | - |
| UC03-SN-01 | Not Run | - | - | - | - |
| UC04-SN-01 | Not Run | - | - | - | - |

