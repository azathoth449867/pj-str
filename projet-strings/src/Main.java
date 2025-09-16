

public class Main {
    public static void main(String[] args) {
        //contenu du champ texte
        String texte = "emememem";

        // codez ici question 1 ( caractère à l'indice 8 )
        System.out.println(texte.charAt(7));
        // codez ici question 2 ( indice du premier e )
        System.out.println(texte.indexOf('e'));
        // codez ici question 3 ( indice du dernier e )
        System.out.println(texte.lastIndexOf('e'));
        // codez ici question 4 ( nombre de caractères de la phrase )
        System.out.println(texte.length());
        // codez ici question 5 ( commence par une majuscule ) ( chercher dans classe Character )
        System.out.println(Character.isUpperCase(texte.charAt(0)));
        // codez ici question 6 ( nombre d'occurences d'un mot )   overlap et non
        String mot = "em";
        int count = 0;
        int index = 0;
        while ((index = texte.indexOf(mot, index)) != -1) {
            count++;
            index += mot.length(); // avance pour ne pas compter les overlaps
        }
        System.out.println(count);
    }
}
