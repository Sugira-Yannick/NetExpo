# NetExpo pour Android

Application Android (Kotlin, WebView) qui embarque tous les modules NetExpo : portail, QCM, Anatomy et schéma logique. Elle fonctionne **entièrement hors ligne**.

## Fonctionnement
Au build, la tâche Gradle `copyNetexpoWeb` copie les pages `*.html` de la racine du dépôt dans les assets de l'APK. L'application les sert via `WebViewAssetLoader` (`https://appassets.androidplatform.net/assets/site/index.html`). Toute modification d'une page est donc reprise au prochain build.

- Bouton retour du téléphone = page précédente
- « Tirer pour rafraîchir »
- Liens externes ouverts dans le navigateur
- Thème clair / sombre aux couleurs NetExpo, Android 8.0 (API 26) et plus

## Obtenir l'APK

### Option 1 : GitHub Actions
Le workflow `.github/workflows/build-apk.yml` (à la racine du dépôt) compile l'application à chaque push. Onglet **Actions** › dernier run › artefact `netexpo-apk`.

### Option 2 : Android Studio
Ouvrez le dossier `android/`, laissez Gradle se synchroniser, puis **Build › Build APK(s)**.

### Option 3 : ligne de commande
Avec le SDK Android (`ANDROID_HOME`) et Java 17, depuis `android/` :
```bash
./gradlew assembleRelease        # Linux / macOS
gradlew.bat assembleRelease      # Windows
```
APK : `app/build/outputs/apk/release/app-release.apk`.

## Personnaliser
| Quoi | Où |
|---|---|
| Nom de l'app | `app/src/main/res/values/strings.xml` |
| Couleurs | `app/src/main/res/values/colors.xml` et `values-night/colors.xml` |
| Icône | `app/src/main/res/drawable/ic_launcher_*.xml` |
| Identifiant / version | `app/build.gradle.kts` › `applicationId`, `versionCode`, `versionName` |

## Play Store
L'APK release est signé avec la clé de debug pour une installation directe. Pour le Play Store, créez votre propre keystore et produisez un `.aab` (`./gradlew bundleRelease`). Ne publiez jamais votre keystore sur GitHub.
