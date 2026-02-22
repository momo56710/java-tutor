# Partie 1 : Les Bases — Exercices

## Concepts abordés
- Structure d'une classe et méthode `main`
- Variables et types de données (`int`, `double`, `boolean`, `String`)
- `System.out.println()` pour afficher
- `Scanner` pour la saisie
- Exécution séquentielle (de haut en bas)

---

## Exercice 1 : Carte d'identité
**Difficulté : Facile**

Créez un programme appelé `CarteIdentite.java` qui :
1. Déclare des variables pour votre prénom, nom, âge et taille (en mètres)
2. Les affiche dans un format lisible comme :
```
=== Carte d'identité ===
Nom : Jean Dupont
Âge : 25
Taille : 1.80m
```

**Indice :** Utilisez `String` pour les noms, `int` pour l'âge, `double` pour la taille.

---

## Exercice 2 : Convertisseur de température
**Difficulté : Facile**

Créez un programme appelé `ConvertTemp.java` qui :
1. Demande à l'utilisateur de saisir une température en Celsius (avec `Scanner`)
2. La convertit en Fahrenheit avec la formule : `F = C * 9.0 / 5.0 + 32`
3. Affiche le résultat

**Exemple :**
```
Entrez la température en Celsius : 100
100°C = 212.0°F
```

**Indice :** Utilisez `double` pour les températures car le résultat peut avoir des décimales.

---

## Exercice 3 : Échanger deux variables
**Difficulté : Moyen**

Créez un programme appelé `EchangerValeurs.java` qui :
1. Déclare deux variables `int` : `a = 10` et `b = 20`
2. Échange leurs valeurs (a devient 20, b devient 10) **sans coder en dur les nouvelles valeurs**
3. Affiche les valeurs avant et après l'échange

**Sortie attendue :**
```
Avant : a = 10, b = 20
Après : a = 20, b = 10
```

**Indice :** Vous aurez besoin d'une troisième variable temporaire pour stocker une valeur pendant l'échange.

---

## Exercice 4 : Calculateur de jours vécus
**Difficulté : Moyen**

Créez un programme appelé `JoursVecus.java` qui :
1. Demande à l'utilisateur son année de naissance
2. Calcule son âge approximatif
3. Estime le nombre de jours vécus (âge * 365)
4. Estime le nombre d'heures vécues (jours * 24)
5. Affiche tous les résultats

**Exemple :**
```
Entrez votre année de naissance : 2000
Vous avez environ 26 ans.
C'est environ 9490 jours !
Soit environ 227760 heures !
```

---

## Exercice 5 : Déboguez ce code !
**Difficulté : Moyen**

Le code suivant contient **4 erreurs**. Trouvez-les et corrigez-les toutes. Créez un fichier `DebuguezMoi.java` :

```java
public class DebuguezMoi {
    public static void main(String[] args) {
        int prix = 19.99;
        String nom = 'Java';
        System.out.println("Produit : " + nom)
        System.out.println("Prix : " + prixx);
    }
}
```

**Indice :** Lisez la section « Erreurs courantes » dans Foundation.java.

---

## Exercice 6 : Imprimante de reçu
**Difficulté : Difficile**

Créez un programme appelé `Recu.java` qui :
1. Demande à l'utilisateur 3 noms d'articles et leurs prix
2. Calcule le total
3. Calcule un pourboire de 15 %
4. Affiche un reçu formaté

**Sortie attendue :**
```
Entrez le nom de l'article 1 : Burger
Entrez le prix de l'article 1 : 12.50
Entrez le nom de l'article 2 : Frites
Entrez le prix de l'article 2 : 5.00
Entrez le nom de l'article 3 : Boisson
Entrez le prix de l'article 3 : 3.50

======= REÇU =======
Burger :     12.5€
Frites :      5.0€
Boisson :     3.5€
--------------------
Sous-total : 21.0€
Pourboire (15%) : 3.15€
Total :      24.15€
====================
```

**Indice :** Utilisez `scanner.nextLine()` pour les noms et `scanner.nextDouble()` pour les prix. Faites attention au mélange de `nextLine()` et `nextDouble()` — vous aurez peut-être besoin d'un `scanner.nextLine()` supplémentaire après chaque `nextDouble()` pour consommer le saut de ligne restant.
