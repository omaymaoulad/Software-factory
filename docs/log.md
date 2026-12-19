# Journal du projet

| N° | Date | Qui | Étape / ticket | Temps | Ce qui a été fait | Problèmes |
| 1 | 2026-12-13 | moi | Étape 1, grilling du brief | 1h | OpenCode (Big Pickle), 13 questions, GLOSSARY.md, ADRs, critères d'acceptation | Hésitation sur l'authentification (hors périmètre). Durée maximale et fenêtre de réservation non demandées par l'agent, ajoutées par moi. |
| 2 | 2026-12-14 | moi | Étape 1, grilling (suite) | 30 min | Big Pickle, 7 questions, mise à jour du glossaire et des ADRs | À compléter : le texte de cette ligne était copié de la ligne 1 |
| 3 | 2026-12-14 | moi | Étape 3, découpage en tickets | 30 min | 8 tickets publiés (#2 à #9) | Rien |
| 4 | 2026-12-14 | moi | Ticket #2, walking skeleton | 1h | Rooms + sélecteur d'utilisateur, tests verts | L'analyse SonarQube a échoué, corrigée ensuite |
| 5 | 2026-12-14 | moi | Ticket #3 | 15 min | Réservation d'une salle disponible | Rien |
| 6 | 2026-12-14 | moi | Ticket #4 | 30 min | Règles de validation des réservations | Rien |
| 7 | 2026-12-15 | moi | Ticket #5 | 30 min | Accès réservé au Staff pour une Restricted Room | Rien |
| 8 | 2026-12-15 | moi | Ticket #6 | 30 min | Anti-chevauchement et test de concurrence | Pas de commit automatique, commit fait par moi (manual:) |
| 9 | 2026-12-15 | moi | Ticket #7 | 24 min | Filtre de disponibilité | Rien |
| 10 | 2026-12-15 | moi | Ticket #8 | 30 min | Page d'une salle, Bookings, grille horaire | Rien |
| 11 | 2026-12-16 | moi | Ticket #9 | 30 min | Annulation par le propriétaire | Rien |
| 12 | 2026-12-18 | moi | Ticket #18, style CSS local | 30 min | Premier style de l'application | Sonar : balise title manquante sur 3 pages |
| 13 | 2026-12-18 | moi | Correctif Sonar (PR #20) | 15 min | Title explicite dans chaque page | J'ai recréé par erreur une branche déjà supprimée (référence obsolète après la fusion de la PR #19) |
| 14 | 2026-12-18 | moi | Demande de changement, rédaction | 30 min | docs/change-request.md écrit par moi | Point « au moins 10 salles » corrigé plus tard |
| 15 | 2026-12-18 | moi | Grilling de la demande de changement | 30 min | Questions Q1 à Q7 et suivantes, ADR-0013 | L'agent proposait 10 salles, j'ai décidé 20 dont 7 restreintes. ADR-0010 remplacé par ADR-0013 |
| 16 | 2026-12-18 | moi | Commit manual: change-request | 15 min | Document aligné avec la décision du grilling | Rien |
| 17 | 2026-12-18 | moi | Mise à jour de la spec #1 | 10 min | Spec alignée sur la demande de changement | Rien |
| 18 | 2026-12-18 | moi | Découpage de la demande de changement | ~20 min | Tickets #21 à #24 publiés | J'ai ajouté un 4e ticket (contrôles de la liste des salles) |
| 19 | 2026-12-18 | moi | Ticket #21 | ~45 min | Page d'accueil, garde du Current User, 20 salles | Rien |
| 20 | 2026-12-18 | moi | Ticket #22 (interrompu) | ~45 min | Début de la page de réservation | Limite du modèle Big Pickle atteinte en cours de session, commit wip |
| 21 | 2026-12-18 | moi | Ticket #22 (reprise) | ~45 min | Suite avec DeepSeek V4 Flash Free, retrait de l'ancienne interface | Build cassé par un BOM UTF-8 dans un fichier Java. Changement de modèle |
| 22 | 2026-12-19 | moi | Ticket #23 | ~30 min | Filtre de type, recherche par nom, tri | La CI a échoué : le Maven Wrapper ne téléchargeait pas Maven 3.10.2 |
| 23 | 2026-12-19 | moi | Ticket #24 | ~50 min | Design beige et marron, salles en cartes | Tests verts mais style invisible dans le navigateur normal : cache du CSS, ancienne instance sur le port 8080. Rendu correct en navigation privée |
| 24 | 2026-12-19 | moi | Rétro | ~30 min | 7 propositions, 2 retenues (test anti-BOM, rappel de handoff), docs/retro.md | Rien |