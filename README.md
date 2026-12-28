![NetExpo](https://repository-images.githubusercontent.com/1489050798/8e89df1f-f7ae-44a8-b532-d44ea7c7689a)

# NetExpo
Modules de révision pour **maîtriser le trafic internet** : comprendre, paquet par paquet, comment circulent les données du câble jusqu'à l'application, couche OSI par couche OSI.

**Ouvrir NetExpo :** https://sugira-yannick.github.io/NetExpo/

**Anatomy interactive :** https://sugira-yannick.github.io/NetExpo/NetExpo_Anatomy.html

## Modules

| Fichier | Module |
|---|---|
| [`index.html`](https://sugira-yannick.github.io/NetExpo/) | Portail : point d'entrée vers tous les modules |
| [`qcm-01-couches-basses.html`](https://sugira-yannick.github.io/NetExpo/qcm-01-couches-basses.html) | QCM 1 : liaison et réseau (34 questions, dont 4 à réponses multiples) |
| [`qcm-02-transport-securite.html`](https://sugira-yannick.github.io/NetExpo/qcm-02-transport-securite.html) | QCM 2 : transport et sécurité (34 questions, dont 4 à réponses multiples) |
| [`qcm-03-applications.html`](https://sugira-yannick.github.io/NetExpo/qcm-03-applications.html) | QCM 3 : applications (34 questions, dont 4 à réponses multiples) |
| [`qcm-04-examen-complet.html`](https://sugira-yannick.github.io/NetExpo/qcm-04-examen-complet.html) | QCM 4 : examen complet (102 questions) |
| [`NetExpo_Anatomy.html`](https://sugira-yannick.github.io/NetExpo/NetExpo_Anatomy.html) | Anatomy : 41 protocoles en 8 zones, modes Parcours, Étape, Simulation, Appliqué et Théorie, filtre OSI, recherche (Ctrl K), 3 captures décodées octet par octet et un flux de paquets commenté pour chaque protocole |
| [`Schema_logique_NetExpo.html`](https://sugira-yannick.github.io/NetExpo/Schema_logique_NetExpo.html) | Schéma logique : réseau local, opérateurs BGP, hiérarchie DNS et hébergeur, filtres par protocole, rejeu animé d'une requête web, zoom, légende, export PDF |
| `android/` | Application Android qui embarque tous les modules (hors ligne) |

La structure et le design reprennent ceux du projet de référence GT2S, page par page. Toutes les pages (portail, QCM, schéma, Anatomy et application Android) utilisent la palette néon sombre de l'Anatomy : voir [`docs/ANALYSE_GT2S.md`](docs/ANALYSE_GT2S.md). La couverture du contenu de référence est détaillée dans [`docs/COUVERTURE.md`](docs/COUVERTURE.md).

Chaque question de QCM a un corrigé détaillé et une référence (RFC ou norme). Tout fonctionne en local, sans connexion et sans envoi de données.

## Utiliser
En ligne : https://sugira-yannick.github.io/NetExpo/. En local : téléchargez le dépôt et ouvrez `index.html` dans un navigateur.

## Application Android
Le workflow `.github/workflows/build-apk.yml` compile l'APK à chaque modification des pages ou de l'application : onglet **Actions** › dernier run « Build APK » › artefact `netexpo-apk`. Détails : [`android/README.md`](android/README.md).

## Licence
[MIT](LICENSE). Les adresses IP et numéros d'AS utilisés dans les exemples sont des plages réservées à la documentation (RFC 5737, RFC 5398).
