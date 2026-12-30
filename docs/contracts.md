# Contrats de données

## Storage 1 : ParsedImage (une ligne JSON par image)
| Champ | Type | Description |
|---|---|---|
| id | String | empreinte SHA-256 du chemin |
| path | String | chemin relatif à data/raw |
| label | "saine" ou "malade" | classe de la feuille |
| width, height | Int | dimensions en pixels |
| channels | Int | nombre de canaux (3 = RVB) |

## Storage 2 : ScoredImage (une ligne JSON par image)
| Champ | Type | Description |
|---|---|---|
| id | String | même id que Storage 1 |
| label | "saine" ou "malade" | vraie classe |
| features | tableau de 16 nombres | ordre = FeatureSpec.names |

Nom des dossiers : storage1/parsed/ et storage2/scored/ (dans data/).