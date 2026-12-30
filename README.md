# plantes-spark

## Contrats de données (P1)

Le module `common/` contient les contrats partagés par tous les pôles :
- `Label` : la classe, `Saine` ou `Malade`
- `LabelRule` : la règle qui transforme un nom de dossier en classe (`healthy` → saine)
- `ParsedImage` (Storage 1) et `ScoredImage` (Storage 2) : les fiches écrites par MS1 et MS2
- `FeatureSpec` : l'ordre officiel des 16 features
- `Codecs` : la traduction entre les fiches et le JSON

Les schémas détaillés sont dans [`docs/contracts.md`](docs/contracts.md).

Pour lancer les tests des contrats :

```bash
sbt "common/test"
```