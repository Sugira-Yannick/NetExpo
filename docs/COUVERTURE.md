# Couverture du contenu de référence

Inventaire des éléments du site de référence (Protocol Explorer) et de leur équivalent dans NetExpo. Le contenu a été réécrit, pas copié. Il est intégré dans la structure GT2S.

## Protocoles (39 sur le site, 41 dans NetExpo)

| Site | NetExpo |
|---|---|
| HTTP, HTTPS, WebSocket, WebRTC, SIP, RTSP, RTMP, QUIC | ✔ (SIP regroupé avec RTP) |
| TCP, UDP, IP, BGP, IPv6 | ✔ |
| DNS, DNS over HTTPS, DNSSEC, DHCP, ICMP, IGMP, NTP | ✔ |
| Ethernet, PPPoE, Wi-Fi (WPA2), WPA3, RADIUS / 802.1X, Captive Portal | ✔ |
| SMTP, POP3, IMAP, FTP, SMB, SSH | ✔ |
| TLS/SSL, HTTP Proxy, SOCKS5, Reverse Proxy, WireGuard, IPsec | ✔ |
| Modbus | ✔ (Modbus/TCP) |
| — | Ajoutés : ARP, NAT |

## Fonctions

| Site | NetExpo | Où |
|---|---|---|
| Liste des protocoles par catégorie (Tous / Base / Application / Sécurité) | ✔ 8 zones colorées GT2S | Anatomy, colonne gauche |
| Sélecteur de couche OSI 1 à 7 | ✔ | Anatomy, filtre OSI |
| Recherche Ctrl K | ✔ | Anatomy |
| Étapes détaillées par protocole (231 étapes : titre, sous-titre, explication) | ✔ 239 étapes rédigées pour NetExpo, avec navigation ‹ › et étape en cours (231 + ARP et NAT) | Anatomy, fiche « Étapes détaillées » |
| Explication de chaque paquet | ✔ une explication par paquet dans chaque flux | Anatomy, mode Capture |
| Explication de chaque champ d'en-tête | ✔ 67 champs expliqués (Ethernet, IPv4, UDP, TCP, DNS, HTTP, DHCP, ARP, ICMP) | Anatomy, mode Capture, « Champ sélectionné » |
| Vue d'ensemble (couche, port, transport, RFC) | ✔ | Anatomy, fiche |
| Vue Réseau (topologie animée) | ✔ | Schéma logique + bus animé de l'Anatomy |
| Vue Séquence | ✔ diagramme de séquence | Anatomy, mode Capture |
| Flux de paquets (n°, temps, source, destination, protocole, info, taille) | ✔ pour chaque protocole | Anatomy, mode Capture |
| Lecture, avancer, réinitialiser, vitesse | ✔ | Anatomy, mode Capture |
| — | Ajouté : décodage champ par champ et hexadécimal (requête web, DHCP, ARP + ICMP) | Anatomy, mode Capture |
| — | Ajouté : QCM (34 / 34 / 34 / 102 questions) | Portail |

## Non repris, volontairement

- **Traductions en 24 langues** : NetExpo est en français uniquement.
- **Bascule thème clair / sombre** : tout NetExpo utilise la palette néon sombre de l'Anatomy.
- **Boutons de mise en page** (masquer le panneau, plein écran, raccourcis clavier) : non prioritaires, la mise en page à trois colonnes de GT2S est conservée.
