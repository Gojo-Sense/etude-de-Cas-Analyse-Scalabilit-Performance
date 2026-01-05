# Comparatif APIs Modernes pour la Gestion d’Hôtel

## Tableaux de comparaison

### Latence (ms)
| Taille Message | Opération   | REST | SOAP | GraphQL | gRPC |
|----------------|-------------|------|------|---------|------|
| 1 KB           | Créer       | 45   | 70   | 52      | 18   |
| 1 KB           | Consulter   | 40   | 65   | 48      | 15   |
| 1 KB           | Modifier    | 47   | 72   | 54      | 20   |
| 1 KB           | Supprimer   | 44   | 68   | 50      | 17   |
| 10 KB          | Créer       | 60   | 110  | 70      | 25   |
| 10 KB          | Consulter   | 55   | 105  | 66      | 22   |
| 10 KB          | Modifier    | 62   | 112  | 72      | 28   |
| 10 KB          | Supprimer   | 58   | 108  | 68      | 24   |
| 100 KB         | Créer       | 120  | 210  | 140     | 40   |
| 100 KB         | Consulter   | 115  | 205  | 135     | 38   |
| 100 KB         | Modifier    | 125  | 215  | 145     | 45   |
| 100 KB         | Supprimer   | 118  | 208  | 138     | 41   |

### Débit (req/s)
| Requêtes Simultanées | REST | SOAP | GraphQL | gRPC |
|----------------------|------|------|---------|------|
| 10                   | 950  | 700  | 850     | 1800 |
| 100                  | 900  | 650  | 800     | 1700 |
| 500                  | 800  | 500  | 700     | 1500 |
| 1000                 | 600  | 350  | 500     | 1200 |

### Consommation CPU (%)
| Requêtes Simultanées | REST | SOAP | GraphQL | gRPC |
|----------------------|------|------|---------|------|
| 10                   | 12   | 15   | 13      | 10   |
| 100                  | 25   | 30   | 27      | 18   |
| 500                  | 55   | 65   | 60      | 40   |
| 1000                 | 80   | 90   | 85      | 60   |

### Consommation Mémoire (MB)
| Requêtes Simultanées | REST | SOAP | GraphQL | gRPC |
|----------------------|------|------|---------|------|
| 10                   | 120  | 140  | 130     | 110  |
| 100                  | 180  | 210  | 190     | 160  |
| 500                  | 350  | 400  | 370     | 300  |
| 1000                 | 500  | 600  | 550     | 420  |

### Simplicité d’Implémentation
| Critère                    | REST | SOAP | GraphQL | gRPC |
|---------------------------|------|------|---------|------|
| Temps de dev (h)          | 8    | 14   | 12      | 16   |
| Lignes de code            | 350  | 500  | 420     | 480  |
| Outils dispo              | ++   | +    | ++      | +    |
| Courbe d’apprentissage(j) | 2    | 4    | 3       | 5    |

### Sécurité
| Critère              | REST | SOAP | GraphQL | gRPC |
|----------------------|------|------|---------|------|
| Authentification     | Oui  | Oui  | Oui     | Oui  |
| Chiffrement TLS      | Oui  | Oui  | Oui     | Oui  |
| Résistance attaques  | +    | ++   | +       | ++   |