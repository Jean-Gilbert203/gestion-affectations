# Guide rapide de déploiement

## Cycle de travail

1. Faire les modifications dans le code source.
2. Lancer la compilation et le packaging Maven : `mvn clean package`.
3. Déployer le fichier WAR généré : `target/gestion-affectations.war`.
4. Redémarrer Tomcat 9 si nécessaire.
5. Ouvrir l'application dans le navigateur.

## URL de l'application

- [http://localhost:8080/gestion-affectations/](http://localhost:8080/gestion-affectations/)

## Rappel important

- Les modifications se font dans `src/main/java` et `src/main/webapp`.
- Le fichier à déployer est le WAR dans `target`.
- Si l'ancienne interface apparaît encore, faire un rechargement forcé du navigateur avec `Ctrl+F5`.
