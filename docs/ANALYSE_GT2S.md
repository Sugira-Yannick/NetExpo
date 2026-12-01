# Analyse du projet de référence GT2S et transposition dans NetExpo

Ce document décrit, fichier par fichier, la structure, le fonctionnement, les couleurs et le design du dépôt GT2S, puis ce que NetExpo en reprend et ce qu'il ajoute. Le contenu de NetExpo (protocoles, questions, schémas) est rédigé spécifiquement pour le thème « maîtriser le trafic internet » ; seule l'architecture des pages suit GT2S.

## 1. Vue d'ensemble de GT2S

| Fichier GT2S | Lignes | Rôle | Palette |
|---|---|---|---|
| `index.html` | 405 | Portail : cartes vers chaque module, `launchQCM()` | Teal clair |
| `qcm-b7-01-...html.html` | 1 021 | QCM 1 (67 questions), moteur le plus complet | Teal clair |
| `qcm-b7-02-...html.html` | 2 016 | QCM 2 (100 questions) | Teal clair |
| `qcm-b7-03-...html.html` | 1 637 | QCM 3 (70 questions) | Teal clair |
| `qcm-b7-04-...jury-150.html` | 2 390 | Examen jury (150 questions) | Teal clair |
| `GT2S_Anatomy.html` | 1 455 | Exploration interactive des couches | Néon sombre |
| `Schema_logique_GT2S.html` | 3 468 | Schéma d'architecture interactif | Bleu-violet clair + diagramme sombre |
| `README.md` | 2 | Présentation minimale | — |

Toutes les pages sont des fichiers HTML autonomes : CSS et JavaScript en ligne, aucune dépendance de build, polices Google Fonts. Elles fonctionnent hors ligne (hors polices).

## 2. Portail (`index.html`)

- **Structure** : en-tête avec titre et sous-titre, grille de cartes (une par module), pied de page.
- **Fonctionnement** : `launchQCM(n)` ouvre le QCM correspondant ; les autres cartes sont de simples liens.
- **Couleurs** : `--accent:#0e7c86`, fond `#f3f6f4`, thème sombre automatique (`#0b1413` / accent `#3fc2b9`).
- **NetExpo** : en-tête et CSS repris tels quels, 6 cartes (4 QCM, Anatomy, Schéma), compteurs 34 / 34 / 34 / 102.

## 3. QCM (`qcm-b7-0x`)

- **Structure** : écran d'accueil (niveau, compétences évaluées), écran question (barre de progression, énoncé, options, explication + référence), écran résultats (score, réussite par compétence, revue détaillée).
- **Données** : tableau `questions` d'objets `{comp, q, opts, correct, exp, ref}` et tableau des compétences.
- **Fonctionnement** : `renderQuestion`, `selectAnswer`, `showResults`, `renderReview`. Seul le QCM 1 gère les questions à réponses multiples (`type:"multi"`, `toggleMulti`, bouton `validateBtn`, `isCorrectAnswer`) ; les QCM 2 à 4 utilisent un moteur réduit à réponse unique.
- **Couleurs** : même palette teal que le portail, réussite verte, erreur rouge.
- **NetExpo** : les quatre QCM utilisent le moteur du QCM 1 (le plus complet), donc chacun propose 4 questions à réponses multiples en plus des 30 à réponse unique. Le QCM 4 regroupe les 102 questions.

## 4. Anatomy (`GT2S_Anatomy.html`)

- **Design** : thème néon sombre, `--bg:#080812`, `--bg2:#0d0d1e`, `--bg3:#12122a`, accent `--p:#4af2c8`, textes `#c8d5e0` / `#8899aa` / `#445566`. Polices Orbitron (titres), JetBrains Mono (données), Rajdhani (texte).
- **Structure** : barre supérieure (logo, boutons de mode), trois colonnes : pile des couches à gauche, bus d'animation au centre (canvas + connecteurs), panneau d'information à droite ; journal type terminal en bas ; fenêtre modale « A + B = C ».
- **Données** : `ZONES` (couches colorées), `ITEMS` (fiches : zone, sous-titre, lacune, liens, tags, procédures, explication), `SCENARIOS` (simulations pas à pas), `THEORY` (thèmes théoriques).
- **Fonctionnement** :
  - Démarrage animé (`startBoot`), sélection d'une couche (`selectLayer`, `activateLayer`), fiche dans `renderInfo`.
  - Modes Parcours et Étape (`stepNext`, `jumpTo`), Simulation (`toggleSim`, `startScenario`, `simNext`, `spawnPacket`), mode appliqué au projet, Théorie (`toggleTheory`, `theoryHopNext`, `showPureTheory`).
  - Journal (`logMsg`) et état système (`setSysState`, `setProcessing`).
- **NetExpo** : fichier GT2S repris comme base, données remplacées par 8 zones (Liaison, Réseau, Routage & tunnels, Transport, Sécurité, Web & nommage, Services & messagerie, Temps réel), 41 protocoles, 5 simulations et 3 thèmes théoriques. Le mode « Adapté » devient « 🧩 Appliqué ».
- **Ajouts propres à NetExpo** : filtre par couche OSI, recherche globale (Ctrl K), mode Capture qui affiche un diagramme de séquence, l'arbre des champs et le dump hexadécimal de vrais paquets (requête web DNS + TCP + HTTP, DHCP DORA, ARP + ICMP), avec surlignage des octets du champ sélectionné, plus un flux de paquets commenté pour chacun des autres protocoles (temps, source, destination, protocole, info, taille, explication) ; bouton « 📡 Voir les paquets » dans la fiche.

## 5. Schéma logique (`Schema_logique_GT2S.html`)

- **Design** : page claire bleu-violet (`--bg:#eef3f8`, `--bg-deep:#dfe8f7`, `--brand:#123454`, texte `#102033`), cartes blanches arrondies, bandeau de décision en dégradé sombre vers violet, puis une zone de diagramme sombre (`--panel-dark:#0d1728`, styles `nf-*`).
- **Structure** : hero (titre, résumé, pastilles, trois cartes Objectif / Adressage / Vigilance), bandeau de décision, vue logique (barre d'outils + diagramme SVG), sections d'analyse (cartes, tableaux d'interconnexion et d'adressage, points de validation, note finale).
- **Fonctionnement** :
  - Filtres en pastilles `.nf-vpill` qui isolent les nœuds et liens portant l'attribut `data-vlans`.
  - Info-bulles `#nf-tip` (`showTip`, `moveTip`), légende, zoom et déplacement (`applyZoom`), export PDF (`nfExportPDF`).
  - Liens animés en pointillés avec `animateMotion`, compteurs animés (`animCount`), tableau généré (`buildTable`).
- **NetExpo** : en-tête, styles `nf-*` et script de zoom repris ; diagramme réécrit en 4 zones (réseau local, opérateurs BGP, hiérarchie DNS, hébergeur) et 17 nœuds. Les pastilles filtrent par protocole (DNS, TCP, TLS, HTTP, BGP, DHCP, ARP, SMB, RTSP, IGMP, SMTP) au lieu de VLAN.
- **Ajout** : rejeu animé d'une requête web en 12 paquets (« ▶ Rejouer la requête web » ou pas à pas « Étape ▶ ») avec journal synchronisé.

## 6. Palette commune

Sur demande, la palette néon sombre de l'Anatomy (`#080812`, `#0d0d1e`, `#12122a`, accent `#4af2c8`, polices Orbitron et JetBrains Mono) s'applique à tout NetExpo : portail, QCM, schéma logique et application Android. La structure de chaque page reste celle de son modèle GT2S.

## 7. Ce qui est volontairement différent

- **Contenu** : aucune donnée GT2S (machines, VLAN, adresses du projet) n'est conservée. Les adresses publiques et numéros d'AS viennent des plages de documentation (RFC 5737, RFC 5398).
- **Application Android** (`android/`) et workflow `build-apk.yml` : absents de GT2S, ajoutés pour embarquer les pages hors ligne.
- **README, LICENCE (MIT), `.gitignore`** : plus complets que dans GT2S, pour un dépôt public.
