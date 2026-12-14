# plantes-spark

Classification d'images de feuilles en deux classes, **saine** et **malade**, à partir du dataset Kaggle « plant disease classification merged dataset ».

## Architecture

```
DB0 (images + manifeste)
  → MS1 Parsing  → Storage 1
  → MS2 Scoring  → Storage 2
  → Python (scikit-learn, export ONNX)
  → MS3 Prédiction → Storage 3
  → Streamlit (dashboard)
```

Les services ne s'appellent jamais directement. Ils échangent uniquement via le stockage. Les schémas sont décrits dans [`docs/contracts.md`](docs/contracts.md).

## Stack

- Spark Core Scala (3 microservices), Scala 2.12, Spark 3.5.1
- Python : entraînement scikit-learn, export ONNX (skl2onnx)
- Streamlit : dashboard de prédictions en batch
- ONNX Runtime Java dans MS3, modèle diffusé avec `sc.broadcast`

## Règles techniques

- **Interdit** : `collect()`, `toArray`, `take()`, `toLocalIterator()` sur les données complètes. Les données ne remontent jamais au driver.
- Autorisé : `count()`, `reduce`, `aggregate` sur des résultats très petits, `sc.broadcast`.
- Lecture des images : `sc.binaryFiles` (RDD).
- Écriture : `saveAsTextFile` ou autre sortie distribuée.
- Style fonctionnel : `val` uniquement, fonctions pures, case classes, `Either` pour les erreurs.
- Tests ScalaTest sur chaque transformation. Revue de code obligatoire avant merge.

Le garde-fou `scripts/check_forbidden.sh` est exécuté par le CI.

## Organisation du repo

| Dossier | Contenu | Pôle |
|---|---|---|
| `common/` | contrats, erreurs, spécification des features | P1 |
| `ms1-parsing/` | manifeste DB0, validation, Storage 1 | P2 |
| `ms2-scoring/` | features image, Storage 2 | P3 |
| `ms3-prediction/` | chargement ONNX, prédictions, Storage 3 | P4 |
| `python/`, `streamlit/` | entraînement, export, dashboard | P5 |
| `tests/integration/` | tests bout en bout | P1 |
| `scripts/` | lancement du pipeline, garde-fous | P1 |

## Prérequis

- JDK 11
- sbt 1.9.x
- Python 3.10+ avec `pip install -r python/requirements.txt`
- Spark 3.5.1 (local ou cluster)

## Lancer le projet

```bash
# 1. Tests unitaires et garde-fous
sbt "common/test"
bash scripts/check_forbidden.sh

# 2. Pipeline complet sur les données (dossier data/, non versionné)
DATA=data SPARK_MASTER=local[*] ./scripts/run_pipeline.sh

# 3. Tests bout en bout (après exécution du pipeline sur tests/fixtures)
DATA=data sbt "integration/test"
```

## Workflow Git

- `main` est protégée : PR obligatoire, CI vert, une approbation minimum.
- Une branche par fonctionnalité, par exemple `ms2/features-hsv`.
- Tout changement de contrat est validé par P1.