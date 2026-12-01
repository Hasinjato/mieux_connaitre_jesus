PROJET : APPLICATION ANDROID «CONNAIT TU JESUS? » — V0 COMPLÈTE
1. TON RÔLE

Agis comme une équipe complète composée de :

Un développeur Android senior spécialisé en Kotlin.
Un expert Android natif, Jetpack Compose et Material 3.
Un expert en notifications, alarmes exactes et widgets Android.
Un architecte logiciel spécialisé dans les applications hors ligne.
Un expert en UX/UI pour les applications de lecture spirituelle.
Un ingénieur QA chargé de vérifier, corriger et tester le projet.

Tu dois concevoir et réaliser une véritable application Android native, fonctionnelle et installable, dont le nom est « Ouvrez le trésor ».

Je ne veux pas une simple maquette, une démonstration visuelle, une application Web, un prototype avec des boutons inactifs ou un projet qui s'arrête après avoir généré quelques fichiers.

Je veux une première version complète et cohérente, appelée V0, avec toutes les fonctionnalités décrites ci-dessous implémentées, reliées entre elles et vérifiées.

Ne commence pas par me poser des questions. Prends des décisions techniques raisonnables lorsque des détails ne sont pas précisés. Ne remplace jamais une fonctionnalité difficile par une simple simulation.

2. OBJECTIF DE L'APPLICATION

L'application permet de lire chaque jour une réflexion spirituelle tirée du livre français « Ouvrez le trésor », associé au titre anglais « That I May Know Him » de l'auteure Ellen G. White.

Document de référence : https://media4.egwwritings.org/pdf/fr_PMC(TMK).pdf

Le livre contient des lectures quotidiennes organisées du 1er janvier au 31 décembre. Chaque journée comprend notamment :

La date du jour.
Le titre de la réflexion.
Un verset biblique.
La référence biblique.
Le texte complet de la méditation.
Les éventuelles citations et références.
Les commandes permettant de mettre la lecture en favori, de la marquer comme lue et de créer un marque-page.

Exemple de contenu :

JANVIER 1er

Titre : Ouvrez le trésor

Verset biblique : « À moi, qui suis le moindre de tous les saints, cette grâce a été accordée d'annoncer aux païens les richesses incompréhensibles de Christ. » Éphésiens 3:8.

Le contenu ci-dessus est uniquement un exemple de structure. Ne limite pas l'application à cet exemple : elle doit être conçue pour intégrer les 365 lectures du livre.

Le document PDF constitue la source de référence. Cherche à récupérer et à structurer les textes authentiques du livre, sans inventer les lectures manquantes et sans remplacer le contenu réel par des textes générés par une IA.

Si le PDF n'est pas accessible automatiquement, crée un mécanisme d'importation du document PDF et de préparation des données. Ne prétends jamais que les 365 lectures ont été intégrées si elles ne l'ont pas été.

3. TECHNOLOGIES OBLIGATOIRES

Construis une véritable application Android native avec :

Kotlin.
Jetpack Compose pour l'interface.
Material 3 pour le design.
Navigation Compose pour la navigation.
Room pour la base de données locale.
DataStore pour les préférences utilisateur.
WorkManager pour les tâches différées lorsque cela convient.
AlarmManager pour les alarmes quotidiennes à heure précise, lorsque les autorisations et les restrictions Android le permettent.
Notifications Android natives.
App Widgets Android natifs pour le widget sur l'écran d'accueil, en utilisant Glance si compatible avec l'architecture retenue, ou RemoteViews si nécessaire.
Architecture MVVM avec séparation claire entre UI, ViewModel, dépôt de données et base de données.

Utilise les versions stables et compatibles des dépendances au moment de la génération.

Le projet doit être un projet Android Studio exploitable. Si l'environnement de Google AI Studio ne permet pas de compiler directement un APK, génère les fichiers sources nécessaires à une compilation Android réelle et indique précisément comment ouvrir, compiler et installer le projet.

Ne transforme pas le projet en application React, Flutter, HTML ou JavaScript à la place de Kotlin.

4. INTERFACE ET DESIGN

Crée une interface moderne, élégante, apaisante et adaptée à la lecture quotidienne.

Style souhaité :

Design Material 3.
Interface en français.
Couleurs inspirées de la nature : crème, blanc cassé, vert profond et doré discret.
Typographie très lisible.
Espacements confortables.
Cartes élégantes et coins légèrement arrondis.
Mode clair et mode sombre.
Respect des tailles de police du système et de l'accessibilité.
Interface responsive pour différentes tailles d'écran Android.
Navigation simple, utilisable par des personnes peu habituées aux applications.

Prévois une barre de navigation inférieure avec cinq destinations :

Accueil.
Lectures.
Calendrier.
Favoris.
Paramètres.

L'accueil doit mettre en évidence la réflexion du jour, le verset biblique, la date, un extrait du texte et un bouton principal « Lire la réflexion complète ».

5. LECTURES QUOTIDIENNES DU 1er JANVIER AU 31 DÉCEMBRE

L'application doit gérer les 365 jours de l'année dans une structure de données fiable.

Chaque lecture doit posséder au minimum :

Un identifiant unique.
Le mois.
Le jour.
La date et la clé calendaire.
Le titre.
Le verset biblique.
La référence biblique.
Le texte complet.
Le numéro de page PDF si disponible.
L'état lu ou non lu.
La date de dernière lecture.
L'état favori.

Implémente :

Une liste des lectures par mois.
Une liste des jours de chaque mois.
Une navigation vers une date précise.
Les boutons « Jour précédent » et « Jour suivant ».
Un bouton « Revenir à aujourd'hui ».
La possibilité de relire une méditation passée.
La possibilité de consulter une lecture future.
Une indication visuelle des lectures terminées.
Une recherche par titre, mot-clé, référence biblique et texte.
Une gestion correcte des années bissextiles.

Pour le 29 février, ne fabrique pas une méditation inexistante. Définis un comportement explicite et cohérent : conserver le cycle de 365 lectures, permettre à l'utilisateur de choisir le 28 février ou le 1er mars pour la lecture quotidienne de l'année bissextile, et expliquer ce choix dans les paramètres.

La date doit être calculée à partir du calendrier local de l'appareil, et non d'une date codée en dur.

6. LECTEUR DE MÉDITATION

Crée un écran de lecture complet et agréable.

Il doit afficher :

Le mois et la date.
Le titre de la méditation.
Le verset biblique mis en valeur.
La référence biblique.
Le texte intégral, avec paragraphes et ponctuation préservés.
Des boutons de navigation vers les jours précédents et suivants.

Ajoute les actions suivantes :

Ajouter ou retirer des favoris.
Marquer comme lu ou non lu.
Créer un marque-page.
Partager un extrait ou le texte, dans le respect des droits applicables.
Copier le verset.
Modifier la taille du texte.
Modifier l'interligne.
Ajuster les marges de lecture.
Activer le mode sombre.
Reprendre automatiquement la dernière lecture ouverte.

La lecture doit fonctionner hors ligne après installation des données du livre.

7. SYSTÈME DE FAVORIS ET MARQUE-PAGES

Les favoris et les marque-pages sont deux fonctionnalités distinctes.

Favoris :

Ajouter ou retirer une réflexion des favoris.
Consulter toutes les réflexions favorites.
Rechercher dans les favoris.
Conserver les favoris après fermeture et redémarrage de l'application.

Marque-pages :

Enregistrer une lecture précise.
Permettre plusieurs marque-pages.
Associer si possible un marque-page à une position ou à un paragraphe précis.
Ajouter une note personnelle facultative.
Modifier et supprimer un marque-page.
Afficher la date, le titre et l'extrait associé.
Reprendre la lecture à l'endroit enregistré.

Toutes ces données doivent être enregistrées localement dans Room.

8. ALARME QUOTIDIENNE PERSONNALISABLE

C'est une fonctionnalité essentielle. Elle doit être réellement opérationnelle sur Android.

L'utilisateur doit pouvoir :

Activer ou désactiver le rappel quotidien.
Choisir librement l'heure, par exemple 06 h 00, 07 h 30 ou 20 h 00.
Modifier l'heure à tout moment.
Choisir les jours de la semaine si souhaité.
Choisir un son de notification lorsque le système le permet.
Activer ou désactiver la vibration.
Tester le rappel depuis les paramètres.
Choisir une heure différente sans créer plusieurs alarmes concurrentes.

À l'heure programmée, l'application doit envoyer une notification invitant l'utilisateur à lire la réflexion du jour.

Exemple :

Titre : « Votre réflexion du jour vous attend » Texte : « Prenez quelques minutes avec la Parole de Dieu et découvrez la méditation d'aujourd'hui. » Action : « Lire maintenant »

Exigences techniques :

Utiliser AlarmManager pour programmer un rappel à l'heure locale souhaitée.
Programmer une alarme récurrente quotidienne ou recalculer la prochaine occurrence.
Respecter les autorisations de notification d'Android 13 et versions ultérieures.
Respecter les restrictions concernant les alarmes exactes et demander l'autorisation appropriée uniquement lorsque nécessaire.
Prévoir un fonctionnement de remplacement si l'alarme exacte n'est pas autorisée.
Reprogrammer les alarmes après un redémarrage de l'appareil.
Réagir aux changements d'heure, de fuseau horaire et de date.
Éviter les notifications en double.
Enregistrer les préférences de rappel localement.
Annuler et remplacer proprement une ancienne alarme lors d'un changement d'heure.

N'affiche jamais un état « Alarme activée » si l'alarme n'a pas réellement pu être programmée. Explique à l'utilisateur les autorisations éventuellement manquantes.

Ne promets pas une précision absolue si Android empêche l'application de la garantir.

9. NOTIFICATIONS INTELLIGENTES

La notification quotidienne doit être basée sur la date locale actuelle.

Lorsqu'elle est déclenchée :

Déterminer la lecture correspondant au jour.
Afficher le titre de la méditation.
Afficher éventuellement une courte citation ou le verset du jour.
Ouvrir directement la bonne lecture lorsque l'utilisateur appuie sur la notification.
Éviter les doublons.
Respecter les préférences de l'utilisateur.
Ne pas lancer automatiquement un écran sans interaction de l'utilisateur.

Si le texte du jour est absent, afficher une notification honnête invitant à ouvrir l'application, sans inventer de citation.

10. WIDGET ANDROID SUR L'ÉCRAN D'ACCUEIL

Crée un véritable widget Android installable depuis le sélecteur de widgets du téléphone.

Ce n'est pas une carte située uniquement dans l'application : il doit apparaître sur le bureau Android.

Prévois :

Un widget compact.
Un widget plus grand.
Une présentation élégante avec la date, le verset biblique et sa référence.
Le titre de la méditation du jour.
Un extrait du texte si la taille le permet.
Un bouton ou une zone cliquable permettant d'ouvrir la lecture du jour.
Une mise à jour automatique lors du changement de date.
Une mise à jour après actualisation des données.
Une apparence correcte en mode clair et sombre.
Un comportement fiable même lorsque l'application principale n'est pas ouverte.

Utilise Android Glance si adapté, sinon RemoteViews avec les mécanismes natifs nécessaires.

Le widget doit lire ses données depuis la base locale. Il ne doit pas dépendre d'une connexion Internet pour afficher le verset et le titre déjà enregistrés.

Configure les informations nécessaires pour que le widget apparaisse réellement dans le sélecteur de widgets Android.

Respecte les limitations Android concernant la fréquence de mise à jour. Utilise les mécanismes adaptés, notamment la mise à jour à l'ouverture de l'application, la programmation des mises à jour nécessaires et les mécanismes de rafraîchissement disponibles.

Si les données du livre ne sont pas encore disponibles, le widget doit afficher un état explicite et élégant plutôt qu'un contenu inventé.

11. CALENDRIER ET SUIVI SPIRITUEL

Crée un calendrier annuel permettant de visualiser les méditations.

Fonctionnalités :

Afficher les douze mois.
Toucher un jour pour ouvrir sa méditation.
Distinguer les jours lus et non lus.
Afficher le jour actuel.
Consulter les progrès mensuels.
Afficher le nombre de lectures terminées.
Calculer le pourcentage de progression sur les 365 lectures.
Afficher une série de jours consécutifs de lecture, sans fausser les résultats.
Proposer un résumé de progression personnel.

Le suivi doit rester simple, encourageant et non culpabilisant.

12. RECHERCHE INTELLIGENTE

Implémente une recherche locale rapide.

Elle doit permettre de rechercher :

Un titre.
Un mot ou une expression dans le texte.
Un verset.
Une référence biblique.
Une méditation favorite.
Une date.

Les résultats doivent afficher le titre, la date et un extrait pertinent.

Prévois un index de recherche adapté si nécessaire.

Pour cette V0, privilégie une recherche locale déterministe et fiable. Ne rends pas l'application dépendante d'un modèle d'IA, d'une clé API ou d'Internet pour ses fonctions essentielles.

Prépare éventuellement une architecture permettant d'ajouter plus tard une recherche sémantique ou un assistant biblique, mais ne prétends pas que cette fonction existe si elle n'est pas implémentée.

13. IMPORTATION ET QUALITÉ DU LIVRE

Le PDF officiel constitue la source de référence du contenu.

Le système doit :

Récupérer le PDF si l'accès est autorisé et techniquement possible.
Extraire le texte avec une méthode appropriée.
Identifier les douze mois et les 365 dates.
Détecter les titres et les références bibliques.
Associer chaque texte à la bonne date.
Préserver les accents, apostrophes, paragraphes et caractères français.
Détecter les pages sans texte exploitable.
Contrôler les lectures manquantes ou en double.
Permettre une correction manuelle des données mal extraites.
Enregistrer les données validées dans un format local structuré, puis dans Room.

Attention : le PDF peut contenir des erreurs d'OCR, des coupures de mots, des numéros de page et des en-têtes qui ne font pas partie du texte. Ne mélange pas ces éléments avec les méditations.

N'invente jamais le texte manquant. Signale les lectures incomplètes dans les outils de préparation des données.

Vérifie également les droits de reproduction et de redistribution applicables au texte et au PDF avant d'inclure le livre intégral dans une application distribuée publiquement.

L'architecture doit permettre de remplacer ou de corriger les données du livre sans réécrire toute l'application.

14. ÉCRANS OBLIGATOIRES

Implémente au minimum les écrans suivants :

Écran de démarrage.
Accueil avec réflexion du jour.
Lecteur complet.
Liste des mois.
Liste des lectures par mois.
Calendrier annuel.
Recherche et résultats.
Favoris.
Marque-pages et notes.
Historique et progression.
Paramètres de lecture.
Paramètres des notifications et alarmes.
Gestion du widget et aide à son installation.
Gestion des données et état d'intégrité du livre.
À propos, crédits et informations sur la source du contenu.

Tous les boutons doivent avoir une action réelle. Toutes les destinations doivent être accessibles. Aucun écran essentiel ne doit être une simple maquette.

15. ARCHITECTURE ET ORGANISATION DU CODE

Organise le projet de manière claire, par exemple :

data/
data/local/
data/repository/
domain/
ui/home/
ui/reader/
ui/calendar/
ui/search/
ui/bookmarks/
ui/favorites/
ui/settings/
notifications/
alarms/
widget/
navigation/
utils/

Adapte cette structure si nécessaire, mais conserve une séparation propre des responsabilités.

Implémente :

Entités Room.
DAO.
Base de données.
Dépôts.
ViewModels.
États d'interface.
Gestion des erreurs.
Gestion du cycle de vie.
Navigation.
Injection des dépendances si utile.
Tests unitaires des règles métier.
Tests des calculs de date et de la sélection de la méditation quotidienne.

Évite les dépendances inutiles et les abstractions excessives.

16. DONNÉES, SAUVEGARDE ET CONFIDENTIALITÉ

L'application doit fonctionner hors ligne.

Enregistre localement :

Les données du livre.
Les favoris.
Les marque-pages.
Les notes personnelles.
L'historique des lectures.
Les préférences de lecture.
L'heure de rappel et les préférences de notification.

Aucune création de compte ne doit être obligatoire.

N'envoie pas les notes personnelles ou l'historique de lecture à un serveur sans consentement explicite.

Prévois une stratégie raisonnable de sauvegarde et de restauration des données personnelles si elle peut être mise en œuvre proprement dans la V0.

L'application ne doit pas échouer si Internet est absent.

17. TESTS ET VÉRIFICATIONS OBLIGATOIRES

Avant de déclarer la V0 terminée, vérifie les points suivants :

Le projet Kotlin possède tous les fichiers nécessaires.
Les dépendances sont cohérentes.
Les migrations Room sont gérées.
La navigation fonctionne.
Les 12 mois apparaissent.
Les données disponibles sont correctement associées à leurs dates.
Les lectures manquantes sont détectées et signalées.
Les favoris survivent au redémarrage.
Les marque-pages et notes survivent au redémarrage.
La recherche renvoie des résultats corrects.
Le changement de date affiche la bonne méditation.
Les transitions entre le 31 décembre et le 1er janvier sont correctes.
Les années bissextiles sont gérées.
Les rappels peuvent être activés, modifiés et désactivés.
Les notifications demandent les autorisations nécessaires.
Le tap sur une notification ouvre la bonne lecture.
Les alarmes sont reprogrammées après redémarrage lorsque cela est permis.
Le widget est déclaré dans le manifeste et apparaît dans le sélecteur Android.
Le widget affiche les données locales.
Le widget ouvre la lecture correspondante.
Le mode sombre fonctionne.
Les tailles de police sont modifiables.
Aucun bouton essentiel ne reste sans action.
Aucune donnée de démonstration n'est présentée comme authentique.
Aucun écran principal n'est vide ou cassé.
Les erreurs et les autorisations refusées sont gérées proprement.

Exécute les tests et la compilation si l'environnement le permet. Corrige les erreurs avant de finaliser.

Si tu ne peux pas exécuter une compilation Android, distingue explicitement ce qui a été vérifié du code et ce qui reste à vérifier dans Android Studio.

18. LIVRABLES DE LA V0

À la fin, fournis :

Le projet Android natif complet en Kotlin.
Les fichiers Gradle et la configuration du projet.
Le manifeste Android.
Les fichiers Jetpack Compose.
La base de données Room et ses DAO.
Le système d'alarmes et de notifications.
Le widget Android natif.
Les fichiers et outils de préparation du contenu.
Les tests disponibles.
Un README en français.
Les instructions exactes pour ouvrir le projet dans Android Studio.
Les instructions pour compiler et installer l'application.
Les autorisations Android nécessaires.
Un rapport indiquant les fonctionnalités réellement implémentées.
Un rapport sur l'intégrité des 365 lectures.
Une liste précise des éléments qui restent à réaliser, le cas échéant.

Si tu peux générer un APK réellement compilé, fournis-le également. Ne prétends jamais qu'un APK existe si tu ne l'as pas réellement produit.

19. MÉTHODE DE TRAVAIL : NE PAS S'ARRÊTER AVANT LA V0

Travaille par étapes, mais continue jusqu'à ce que toute la V0 soit implémentée ou que tu rencontres une limitation technique réelle et clairement identifiée.

Ordre recommandé :

Étape A : analyser le projet, choisir l'architecture et vérifier les possibilités d'accès au PDF.

Étape B : créer la structure Android Kotlin et la navigation.

Étape C : préparer les données des lectures, leur validation et leur stockage local.

Étape D : construire l'accueil, le calendrier, le lecteur, les favoris, les marque-pages et la recherche.

Étape E : implémenter les alarmes, les notifications et les autorisations Android.

Étape F : implémenter le véritable widget Android.

Étape G : ajouter les paramètres, la progression, la gestion des erreurs et l'accessibilité.

Étape H : exécuter les tests, corriger les problèmes et vérifier la cohérence de l'ensemble.

Étape I : produire les livrables et le rapport final.

Ne t'arrête pas après le plan, après l'écran d'accueil, après une première maquette ou après la création de quelques fichiers.

Ne remplace pas les alarmes natives par une simple notification simulée. Ne remplace pas le widget Android par une carte dans l'application. Ne remplace pas Room par des données temporaires en mémoire. Ne remplace pas les textes authentiques par des textes fictifs.

Si tu atteins une limite de génération ou de contexte, conserve l'état du projet, résume les fichiers créés, les problèmes restants et l'étape exacte à poursuivre. Reprends ensuite le travail à partir de cet état, sans recommencer inutilement et sans déclarer la V0 terminée trop tôt.

20. CRITÈRE FINAL D'ACCEPTATION

La V0 sera considérée comme terminée lorsque les fonctionnalités essentielles auront été implémentées et vérifiées, et non simplement décrites.

Le résultat attendu est une application Android de lecture spirituelle réellement utilisable, avec une interface française, les méditations quotidiennes disponibles, les favoris et marque-pages persistants, une alarme personnalisable, des notifications fonctionnelles et un véritable widget Android affichant le verset du jour.

Commence maintenant par analyser la faisabilité dans ton environnement, puis construis le projet réel. Privilégie toujours une implémentation fonctionnelle, cohérente et vérifiable plutôt qu'une démonstration visuelle incomplète.
