<p align="center">
  <img src="docs/images/00_banniere.png" alt="Château Nova : gestion de réservations hôtelières en Java" width="100%">
</p>

# Château Nova : gestion de réservations hôtelières en Java

Projet fil rouge du cours **Initiation à la programmation avancée** à SCITI (Seme City Institute of Technology and Innovation). C'est un système de réservation pour un groupe hôtelier, construit **séance après séance** : on part d'un simple calcul de tarif et on arrive à une application **multi-hôtels, testée et sûre en accès concurrent**.

> **Auteur :** Imdad ALARA, Bachelor en Digitalisation et Science des Données, année 2026-2027

---

## Ce que fait le programme

- Gère plusieurs **types de chambres** (Standard, Suite, Junior Suite, Family), chacun avec son propre calcul de prix
- Enregistre des **réservations datées** et **refuse les chevauchements** sur une même chambre
- Applique des **tarifs variables** (haute saison, fidélité, promotion) et des **options à la carte** (petit-déjeuner, spa, parking)
- Propose plusieurs **modes de paiement** (carte, espèces, Mobile Money, virement) et de **notification** (email, SMS)
- **Alerte automatiquement** la réception, le ménage, le client et la comptabilité quand le statut d'une réservation change
- Gère un **groupe de plusieurs hôtels** (Cotonou, Ouidah, Grand-Popo) où **plusieurs réceptionnistes travaillent en même temps** sans jamais créer de double réservation

## Architecture

### Modèle métier

<img src="docs/images/01_modele_metier.png" alt="Diagramme de classes du modèle métier" width="100%">

### Design patterns

| Pattern | Classes | Rôle |
|---|---|---|
| **Strategy** | `StrategieTarif`, `TarifNormal`, `TarifHauteSaison`, `TarifFidelite`, `TarifPromotion` | Changer le mode de calcul du tarif sans modifier `Reservation` |
| **Decorator** | `OptionDecorator`, `OptionPetitDejeuner`, `OptionSpa`, `OptionParking` | Empiler des options payantes autour d'un tarif |
| **Factory** | `ChambreFactory` | Créer toutes les chambres au même endroit |
| **Builder** | `ReservationBuilder` | Construire une réservation étape par étape, de façon lisible |
| **Observer** | `ReservationObserver` et 5 observateurs | Prévenir chaque service quand le statut change |

<img src="docs/images/02_design_patterns.png" alt="Diagramme des design patterns" width="100%">

## Progression par séance

| Séance | Notions | Où les voir |
|---|---|---|
| 1 | Tableaux, boucles, `switch`, méthodes | `ChambresEnMaintenance` |
| 2 | Classes, encapsulation, constructeurs, association | `Chambre`, `Client`, `Reservation` (tarif négatif refusé) |
| 3 | Héritage, redéfinition, polymorphisme | `Standard`, `Suite`, `Family` dans une liste de `Chambre` |
| 4 | Interfaces | `ModePaiement`, `CanalNotification`, `JuniorSuite` |
| 5 | Collections `Set` et `Map`, `equals` / `hashCode` | Clients sans doublon ; comparaison `ArrayList` / `HashMap` |
| 6 | Tri avec `Comparator`, `Map` immuable, `LocalDate` | Tri par date puis par montant |
| 7 | Exceptions personnalisées, `try` / `catch` / `finally` | `ChambreDejaReserveeException`, chevauchement de dates |
| 8 | Strategy, Factory, lambdas | Tarifs variables, `ChambreFactory` |
| 9 | Builder, Decorator | `ReservationBuilder`, options à la carte |
| 10 | Observer | Alertes réception, ménage, client, comptabilité, SMS |
| 11 à 14 | Tests JUnit 5, non-régression, concurrence (`synchronized`, threads, `ExecutorService`), multi-hôtels | Dossier `test/`, `Hotel`, `GroupeHotelier`, `ReceptionnistesMultiHotelsDemo` |

## Exécution

Le `Main` rejoue les démonstrations des séances 1 à 10. Voici un extrait :

<img src="docs/images/03_execution_main.png" alt="Sortie console du Main" width="85%">

### Tests unitaires : 18 sur 18 réussis

Les tests vérifient les tarifs, les refus de réservation, la gestion multi-hôtels, l'accès simultané de plusieurs réceptionnistes et la non-régression des fonctionnalités précédentes.

<img src="docs/images/04_tests_junit.png" alt="Résultat des tests JUnit" width="85%">

### Concurrence : aucune double réservation

Dix réceptionnistes envoient 3 000 demandes en même temps. La méthode `addReservation` est `synchronized`, donc une chambre n'est jamais réservée deux fois le même jour. Chaque hôtel a son propre registre : Ouidah n'attend pas Grand-Popo.

<img src="docs/images/05_concurrence.png" alt="Simulation de réceptionnistes simultanés" width="85%">

## Lancer le projet

**Avec IntelliJ IDEA** (recommandé) : ouvrir le dossier. `src/` (code), `test/` (tests) et `lib/` (JUnit 5) sont déjà configurés. Pour lancer les tests : clic droit sur `test` puis *Run 'All Tests'*.

**En ligne de commande** (JDK 21 ou plus) :

```bash
javac -encoding UTF-8 -d out src/*.java
java -cp out Main                          # démonstrations des séances 1 à 10
java -cp out ReceptionnistesMultiHotelsDemo # 3 hôtels, 15 réceptionnistes simultanés
java -cp out ReceptionistSimulation         # simulation du week-end de Noël
```

## Structure du dépôt

```
chateau-nova-gestion-hotel/
├── src/          # code source (40 classes)
├── test/         # tests JUnit 5
├── lib/          # bibliothèques JUnit 5
└── docs/images/  # diagrammes et captures
```

> `ReceptionistSimulation.java` est le programme de test fourni en séance 13 pour révéler le bug de double réservation. La correction (`synchronized`) a été appliquée dans sa zone de travail, puis reportée dans `GestionReservations`.

## Compétences mobilisées

`Java` · `Programmation orientée objet` · `Design patterns` · `Collections` · `Exceptions` · `JUnit 5` · `Tests de non-régression` · `Programmation concurrente` · `UML`

---

**Contact :** Imdad ALARA · [LinkedIn](https://www.linkedin.com/in/imdad-alara-530a97380) · imdadalara@gmail.com
