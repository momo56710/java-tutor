# Partie 1 : Pour Commencer - Les Bases de Java

## 1. Qu'est-ce qu'un programme ?
- Un programme = suite d'instructions executees par l'ordinateur
- Programme source (texte lisible) vs programme cible (executable)

## 2. Compilation et interpretation
- **Compilateur** : traduit le programme source en programme cible
- **Interpreteur** : execute directement le programme source
- **Java** : approche hybride (compilation en bytecode + interpretation par la JVM)

## 3. Premier programme : Hello World
```java
public class HelloWorld {
    public static void main(String[] args) {
        System.out.println("Hello World");
    }
}
```

## 4. Structure d'un programme Java
- `public class NomClasse { ... }` : declaration de la classe
- `public static void main(String[] args) { ... }` : point d'entree
- Le nom du fichier doit correspondre au nom de la classe

## 5. Variables
- **Declaration** : `type nomVariable;`
- **Affectation** : `nomVariable = valeur;`
- **Declaration + initialisation** : `type nomVariable = valeur;`
- Le `=` est une affectation, PAS une egalite mathematique

## 6. Types de donnees de base
| Type | Description | Exemple |
|---|---|---|
| `int` | Entier | `42` |
| `double` | Nombre decimal | `3.14` |
| `boolean` | Vrai/Faux | `true`, `false` |
| `char` | Caractere unique | `'A'` |
| `String` | Chaine de caracteres | `"Bonjour"` |

## 7. Operateurs de comparaison
- `==`, `!=`, `<`, `>`, `<=`, `>=`

## 8. Entrees/Sorties
- **Sortie** : `System.out.println("texte");` et `System.out.print("texte");`
- **Entree** : Classe `Scanner` (`nextInt()`, `nextDouble()`, `nextLine()`)

## 9. Compilation et execution
```
javac MonProgramme.java    // compilation
java MonProgramme          // execution
```

## 10. Execution sequentielle
- Les instructions s'executent **dans l'ordre**, de haut en bas
- Chaque instruction modifie l'etat de la memoire

## Fichiers du dossier
| Fichier | Description |
|---|---|
| `Foundation.java` | Demo des concepts : variables, types, entrees/sorties, calcul d'age |
| `EXERCISES.md` | Exercices pratiques (6 exercices) |
