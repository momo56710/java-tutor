import java.util.Scanner;

/**
 * ============================================================
 *  PART 1: THE FOUNDATION - Your First Java Program
 *  PARTIE 1 : LES BASES - Votre premier programme Java
 * ============================================================
 *
 *  KEY CONCEPTS / CONCEPTS CLES :
 *  - Every Java program needs a class and a main method
 *    Chaque programme Java a besoin d'une classe et d'une methode main
 *  - Java is COMPILED: Write (.java) -> Compile (javac) -> Run (java)
 *    Java est COMPILE : Ecrire (.java) -> Compiler (javac) -> Executer (java)
 *  - Variables have a TYPE and a NAME
 *    Les variables ont un TYPE et un NOM
 *  - Code runs TOP to BOTTOM, line by line
 *    Le code s'execute de HAUT en BAS, ligne par ligne
 *
 *  HOW TO RUN / COMMENT EXECUTER :
 *  1. Open a terminal in this folder / Ouvrir un terminal dans ce dossier
 *  2. Compile / Compiler :  javac Foundation.java
 *  3. Run / Executer :      java Foundation
 * ============================================================
 */
public class Foundation {
  
                 // Cette variable n'est PAS utilisee dans le programme, elle est juste la pour vous montrer que vous pouvez avoir des variables en dehors de main
    // --------------------------------------------------------
    // This is the ENTRY POINT of every Java program.
    // Ceci est le POINT D'ENTREE de chaque programme Java.
    // The JVM (Java Virtual Machine) looks for this exact method
    // signature to know where to start running your code.
    // La JVM (Machine Virtuelle Java) cherche cette signature exacte
    // de methode pour savoir ou commencer a executer votre code.
    // --------------------------------------------------------

    public static void main(String[] args) {
        // ====================================================
        // SECTION 1: Hello World - The simplest program
        // SECTION 1 : Hello World - Le programme le plus simple
        // ====================================================
        // System.out.println() prints text to the console
        // System.out.println() affiche du texte dans la console
        // "println" means "print line" - it adds a new line at the end
        // "println" signifie "print line" (imprimer une ligne) - ajoute un retour a la ligne
        System.out.println("=== Welcome to Java! ===");
        System.out.println("Hello, World!");
        System.out.println(""); // prints an empty line (for spacing)
                              // affiche une ligne vide (pour l'espacement)


        // ====================================================
        // SECTION 2: Variables & Data Types
        // SECTION 2 : Variables et types de donnees
        // ====================================================
        // A variable is like a LABELED BOX in memory.
        // Une variable est comme une BOITE ETIQUETEE en memoire.
        // You must tell Java what TYPE of data goes in the box.
        // Vous devez dire a Java quel TYPE de donnee va dans la boite.
        //
        // The 4 essential types / Les 4 types essentiels :
        //   int     -> whole numbers (no decimals) / nombres entiers (sans decimales)
        //   double  -> decimal numbers / nombres decimaux
        //   boolean -> true or false / vrai ou faux
        //   String  -> text (notice the capital S!) / texte (notez le S majuscule !)

        System.out.println("=== Variables & Types ===");

        // --- int: for whole numbers / pour les nombres entiers ---
        int age = 20;                    // declaring AND assigning in one line
                                         // declarer ET assigner en une seule ligne
        int year = 2026;
        System.out.println("Age: " + age);        // the + joins text and numbers
                                                   // le + joint le texte et les nombres
        System.out.println("Year: " + year);

        // --- double: for decimal numbers / pour les nombres decimaux ---
        double height = 1.75;            // in meters / en metres
        double temperature = 36.6;
        System.out.println("Height: " + height + "m"); //Height: 1.75m
        System.out.println("Temperature: " + temperature + "°C");

        // --- boolean: true or false (only two options!) ---
        // --- boolean : vrai ou faux (seulement deux options !) ---
        boolean isStudent = true;
        boolean hasLicense = false;
        System.out.println("Is a student? " + isStudent);
        System.out.println("Has a license? " + hasLicense);

        // --- String: text (always in double quotes "") ---
        // --- String : texte (toujours entre guillemets doubles "") ---
        String firstName = "Alice";
        String lastName = "Martin";
        System.out.println("Name: " + firstName + " " + lastName);

        System.out.println(); // spacing / espacement


        // ====================================================
        // SECTION 3: Assignment (=) is NOT equality!
        // SECTION 3 : L'affectation (=) n'est PAS l'egalite !
        // ====================================================
        // The = sign means "PUT this value INTO this variable"
        // Le signe = signifie "METTRE cette valeur DANS cette variable"
        // It does NOT mean "these are equal" like in math.
        // Ca ne signifie PAS "ceux-ci sont egaux" comme en maths.
        System.out.println("=== Assignment Demo ===");

        int score = 10;
        System.out.println("Score starts at: " + score);

        score = score + 5;   // Take the OLD value (10), add 5, store result (15)
                              // Prendre l'ANCIENNE valeur (10), ajouter 5, stocker le resultat (15)
        System.out.println("After score = score + 5: " + score);

        score = 100;          // Completely REPLACES the old value
                              // REMPLACE completement l'ancienne valeur
        System.out.println("After score = 100: " + score);

        System.out.println(); // spacing / espacement


        // ====================================================
        // SECTION 4: Sequential Execution (top to bottom)
        // SECTION 4 : Execution sequentielle (de haut en bas)
        // ====================================================
        // Java runs each line IN ORDER. You CANNOT use a variable
        // before you declare it. Uncomment the line below to see the error:
        // Java execute chaque ligne DANS L'ORDRE. Vous NE POUVEZ PAS utiliser
        // une variable avant de la declarer. Decommentez la ligne ci-dessous :
        // System.out.println(futureVariable);  // ERROR! Not declared yet!
                                                // ERREUR ! Pas encore declaree !

        System.out.println("=== Sequential Execution ===");
        int a = 5;
        int b = 10;
        int sum = a + b;    // 'a' and 'b' MUST exist before this line
                             // 'a' et 'b' DOIVENT exister avant cette ligne
        System.out.println(a + " + " + b + " = " + sum);

        System.out.println(); // spacing / espacement


        // ====================================================
        // SECTION 5: User Input - The Age Calculator
        // SECTION 5 : Entree utilisateur - Le calculateur d'age
        // ====================================================
        // Scanner is Java's tool for reading what the user types.
        // Scanner est l'outil Java pour lire ce que l'utilisateur tape.
        // We create ONE scanner and reuse it for all inputs.
        // On cree UN SEUL scanner et on le reutilise pour toutes les entrees.
        System.out.println("=== Age Calculator ===");

        Scanner scanner = new Scanner(System.in);  // create the input reader
                                                    // creer le lecteur d'entree

        // Ask the user for their name
        // Demander le nom a l'utilisateur
        System.out.print("Enter your name: ");     // print WITHOUT new line
                                                    // afficher SANS retour a la ligne
        String name = scanner.nextLine();           // read a full line of text
                                                    // lire une ligne complete de texte

        // Ask the user for their birth year
        // Demander l'annee de naissance a l'utilisateur
        System.out.print("Enter your birth year: ");
        int birthYear = scanner.nextInt();          // read a whole number
                                                    // lire un nombre entier

        // Calculate the age / Calculer l'age
        int currentYear = 2026;
        int calculatedAge = currentYear - birthYear;

        // Display the result / Afficher le resultat
        System.out.println();
        System.out.println("Hello " + name + "!");
        System.out.println("You are (or will be) " + calculatedAge + " years old in " + currentYear + ".");

        // Always close the scanner when you're done
        // Toujours fermer le scanner quand vous avez termine
        scanner.close();


        // ====================================================
        // SECTION 6: Common Mistakes to Avoid
        // SECTION 6 : Erreurs courantes a eviter
        // ====================================================
        // 1. Missing semicolon -> won't compile at all!
        //    Point-virgule manquant -> ne compilera pas du tout !
        //    int x = 5    // WRONG / FAUX : missing ; / point-virgule manquant
        //    int x = 5;   // CORRECT

        // 2. Wrong type / Mauvais type :
        //    int price = 9.99;     // WRONG/FAUX : 9.99 is a double, not int
        //                          //              9.99 est un double, pas un int
        //    double price = 9.99;  // CORRECT

        // 3. Using a variable before declaring it
        //    Utiliser une variable avant de la declarer :
        //    System.out.println(z); // WRONG/FAUX : z doesn't exist yet / z n'existe pas encore
        //    int z = 42;

        // 4. String with single quotes / String avec guillemets simples :
        //    String s = 'hello';   // WRONG/FAUX : single quotes are for char
        //                          //              les guillemets simples sont pour char
        //    String s = "hello";   // CORRECT

        System.out.println();
        System.out.println("=== Program finished! ===");
    }
}
