# 📅 EduSchedule
### Système de Gestion des Emplois du Temps Scolaires

<p align="center">
  <img src="https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white" />
  <img src="https://img.shields.io/badge/Java_Swing-007396?style=for-the-badge&logo=java&logoColor=white" />
  <img src="https://img.shields.io/badge/MySQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white" />
  <img src="https://img.shields.io/badge/Type-Application_Desktop-8A2BE2?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Contexte-Projet_Universitaire-28a745?style=for-the-badge" />
</p>

---

## 📌 Présentation

**EduSchedule** est une application desktop développée avec **Java Swing** pour la gestion des emplois du temps dans les établissements scolaires. Elle permet aux administrateurs d'organiser les enseignants, les groupes d'étudiants, les salles, les matières et les séances — toutes les données étant sauvegardées de manière persistante dans une base de données **MySQL**.

Le système intègre une **authentification multi-rôles**, offrant à chaque type d'utilisateur un tableau de bord personnalisé adapté à ses besoins.

---

## ✨ Fonctionnalités

### 🔐 Authentification & Gestion des Rôles
- Connexion sécurisée avec **identifiant + mot de passe** vérifiés en base de données
- Trois rôles utilisateur avec des niveaux d'accès différents :
  - 👨‍💼 **Admin** — Accès complet à tous les panneaux de gestion
  - 👨‍🏫 **Enseignant** — Consultation de ses propres séances assignées
  - 🎓 **Étudiant** — Consultation de l'emploi du temps général

### 🛠️ Tableau de Bord Admin
| Module | Description |
|--------|-------------|
| 👤 Utilisateurs | Créer et gérer les comptes Admin, Enseignant et Étudiant |
| 👨‍🏫 Enseignants | Ajouter, modifier et supprimer les fiches enseignants |
| 👥 Groupes | Gérer les groupes d'étudiants avec niveau et section |
| 🏫 Salles | Suivre les salles avec type, capacité et bâtiment |
| 📚 Matières | Gérer les matières avec code, volume horaire et type |
| 📅 Séances | Planifier les séances (jour, heure, enseignant, salle, groupe) |

### 🎓 Vue Étudiant
- Accès en lecture seule à l'emploi du temps complet
- Affiche : **Matière · Jour · Heure**

### 👨‍🏫 Vue Enseignant
- Accès en lecture seule à ses séances personnelles
- Affiche : **Matière · Jour · Heure · Salle · Groupe**

---

## 🏗️ Architecture du Projet

```
EduSchedule/
│
├── 📂 Modèles (Entités)
│   ├── Utilisateur.java
│   ├── Enseignant.java
│   ├── Groupe.java
│   ├── Salle.java
│   ├── Matiere.java
│   └── Seance.java
│
├── 📂 Couche DAO (Accès aux Données)
│   ├── DBConnection.java       ← Connexion MySQL Singleton
│   ├── DAO.java                ← Classe abstraite de base
│   ├── UtilisateurDAO.java
│   ├── EnseignantDAO.java
│   ├── GroupeDAO.java
│   ├── SalleDAO.java
│   ├── MatiereDAO.java
│   └── SeanceDAO.java
│
└── 📂 Couche UI (Java Swing)
    ├── LoginUI.java            ← Point d'entrée
    ├── MainMenuUI.java         ← Tableau de bord Admin
    ├── UserUI.java
    ├── EnseignantUI.java
    ├── GroupeUI.java
    ├── SalleUI.java
    ├── MatiereUI.java
    ├── SeanceUI.java
    ├── VueEnseignantUI.java    ← Vue personnelle Enseignant
    └── VueEtudiantUI.java      ← Vue personnelle Étudiant
```

---

## 🔧 Design Pattern — DAO

L'application suit une architecture **DAO en 3 couches** propre et claire :

```
┌─────────────────────────┐
│       Couche UI         │  Panneaux et fenêtres Java Swing
├─────────────────────────┤
│      Couche DAO         │  PreparedStatement + Requêtes MySQL
├─────────────────────────┤
│  Couche Base de Données │  MySQL via DBConnection (Singleton)
└─────────────────────────┘
```

Chaque classe DAO étend la classe abstraite `DAO<T>` et implémente :
- `ajouter(T objet)` — INSERT
- `modifier(T objet)` — UPDATE
- `supprimer(int id)` — DELETE
- `getTous()` — SELECT ALL

---

## 🗄️ Schéma de la Base de Données

```sql
CREATE DATABASE eduschedule;

-- Table des utilisateurs (tous les rôles)
CREATE TABLE utilisateur (
    id           INT AUTO_INCREMENT PRIMARY KEY,
    identifiant  VARCHAR(100) NOT NULL,
    mot_de_passe VARCHAR(100) NOT NULL,
    role         VARCHAR(50)  NOT NULL   -- 'Admin' | 'Enseignant' | 'Etudiant'
);

-- Autres tables : enseignant, groupe, salle, matiere, seance
```

> 📄 Script SQL complet disponible dans le fichier `eduschedule.sql`

---

## 🚀 Démarrage Rapide

### Prérequis
- Java JDK 8 ou supérieur
- Serveur MySQL (WAMP / XAMPP)
- MySQL Connector/J (`mysql-connector-j.jar`)
- Un IDE Java (IntelliJ IDEA, Eclipse, NetBeans)

### Installation

**1. Cloner le dépôt**
```bash
git clone https://github.com/yassinebmoallem/EduSchedule.git
```

**2. Configurer la base de données**
- Ouvrir **phpMyAdmin** ou MySQL Workbench
- Exécuter le script `eduschedule.sql`

**3. Configurer la connexion à la base de données**

Modifier `DBConnection.java` :
```java
private static final String URL      = "jdbc:mysql://localhost:3306/eduschedule";
private static final String USER     = "root";
private static final String PASSWORD = "";   // votre mot de passe MySQL
```

**4. Ajouter le driver MySQL**
- Ajouter `mysql-connector-j.jar` au classpath du projet

**5. Lancer l'application**
- Exécuter `LoginUI.java` comme point d'entrée principal

### 🔑 Compte Administrateur par Défaut
| Champ | Valeur |
|-------|--------|
| Identifiant | `admin` |
| Mot de passe | `123` |

---

## 🖥️ Captures d'Écran

> _Ajoutez vos captures d'écran ici_

| Écran de Connexion | Tableau de Bord Admin | Vue Enseignant |
|:---:|:---:|:---:|
| _(capture)_ | _(capture)_ | _(capture)_ |

---

## 🎯 Points Techniques Clés

- ✅ **Persistance complète des données** — Les données survivent aux changements de page et aux redémarrages
- ✅ **Contrôle d'accès par rôle** — Chaque rôle voit uniquement ce qui le concerne
- ✅ **Pattern DAO** — Séparation nette entre l'interface et la logique d'accès aux données
- ✅ **PreparedStatement** — Protection contre les injections SQL
- ✅ **Connexion Singleton** — Une seule connexion MySQL partagée via `DBConnection`
- ✅ **Interface cohérente** — Palette de couleurs et mise en page uniformes sur tous les panneaux

---

## 🛠️ Technologies Utilisées

| Technologie | Utilisation |
|-------------|-------------|
| Java | Langage de programmation principal |
| Java Swing | Framework d'interface graphique desktop |
| MySQL | Base de données relationnelle |
| JDBC | Communication Java ↔ MySQL |
| Pattern DAO | Architecture d'accès aux données |
| PreparedStatement | Requêtes SQL sécurisées |

---

## 👨‍💻 Auteur

**Yassine Ben Maallem**
🎓 Projet Universitaire

Pour toute question, suggestion ou collaboration :

- 📧 **Email** : [yassine.bmaalem@gmail.com](mailto:yassine.bmaalem@gmail.com)
- 💼 **LinkedIn** : [Yassine Ben Maallem](https://www.linkedin.com/in/yassine-ben-maalem/)
- 🐙 **GitHub** : [@yassinebmoallem](https://github.com/yassinebmoallem)

---

## 📄 Licence

Ce projet a été développé dans le cadre d'un cours universitaire.
N'hésitez pas à l'utiliser à des fins d'apprentissage.

---

<p align="center">
  Réalisé avec ❤️ en Java Swing & MySQL
</p>
