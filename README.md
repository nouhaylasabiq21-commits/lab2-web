"# lab2-web" 
# 📱 Lab 2 – Application Android : Calcul des Impôts Locaux

## 🎯 Objectif du laboratoire

L'objectif de ce laboratoire est de créer une application Android simple permettant de calculer les impôts locaux d'une habitation.
L'application combine une interface graphique et une logique de calcul afin de démontrer comment Android permet d'interagir avec les données saisies par l'utilisateur.

---

## 🧱 Étape 1 – Création de l’interface

La première étape consiste à concevoir l’interface graphique de l’application.

L’interface contient les éléments suivants :

* **Champ Surface** : permet à l'utilisateur de saisir la surface du logement en mètres carrés.
* **Champ Nombre de pièces** : permet de saisir le nombre de pièces du logement.
* **Case à cocher Piscine** : indique si l’habitation possède une piscine.
* **Bouton Calculer** : déclenche le calcul des impôts.
* **Zone de résultat** : affiche le montant total des impôts calculés.

### ✨ Explication des composants

* **EditText**
  Permet la saisie de données numériques par l'utilisateur.

* **CheckBox**
  Permet d'indiquer si l'habitation possède une piscine.

* **Button**
  Lance le calcul lorsque l'utilisateur appuie dessus.

* **TextView**
  Sert à afficher le résultat du calcul.
  <img width="218" height="407" alt="image" src="https://github.com/user-attachments/assets/56d376b1-bdcf-44d9-a57c-0e0dc37cc5d0" />

  <img width="205" height="403" alt="image" src="https://github.com/user-attachments/assets/484bccff-8b1c-4004-943a-1420b195ce04" />


---

## ⚙️ Étape 2 – Implémentation de la logique de calcul

Dans cette étape, on relie l’interface graphique au code de l’application.

L'application réalise les actions suivantes :

1. Lire les valeurs saisies par l'utilisateur.
2. Vérifier si la case **Piscine** est cochée.
3. Calculer les impôts selon les règles suivantes :

   * Impôt de base basé sur la surface.
   * Supplément selon le nombre de pièces.
   * Supplément supplémentaire si une piscine est présente.
4. Afficher le résultat du calcul dans l’interface.

---

## 🧮 Principe du calcul

Le calcul des impôts repose sur trois éléments :

* **Impôt de base** : proportionnel à la surface du logement.
* **Supplément pour les pièces** : dépend du nombre de pièces.
* **Supplément piscine** : ajouté si la maison possède une piscine.

Le montant total est obtenu en additionnant ces différentes valeurs.

---

## 📌 Résumé

Ce laboratoire permet de comprendre plusieurs notions fondamentales du développement Android :

* Création d'une **interface utilisateur** avec XML
* Interaction entre **interface graphique et code Java**
* Lecture des **données saisies par l'utilisateur**
* Réalisation de **calculs logiques**
* Affichage dynamique des résultats dans l'application

Ce lab illustre comment Android facilite la création d'applications interactives combinant interface graphique et logique métier.

