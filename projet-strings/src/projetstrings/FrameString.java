package projetstrings;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


public class FrameString {
    private JPanel monPanel;
    private JTextArea champString;
    private JButton boutonResultats;
    private JTextField champMot;
    private JPanel panelOccurences;
    private JLabel reponse1;
    private JLabel reponse3;
    private JLabel reponse2;
    private JLabel reponse4;
    private JLabel reponse5;
    private JLabel reponse6;

    public static void main(String[] args) {
        JFrame frame = new JFrame("FrameString");
        frame.setContentPane(new FrameString().monPanel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1100, 600);
        frame.setVisible(true);
        frame.setLocationRelativeTo(null);
    }
	
    public FrameString()
    {
        Ecouteur ec = new Ecouteur ();
        boutonResultats.addActionListener(ec);
    }

    private class Ecouteur implements ActionListener
    {
        @Override
        public void actionPerformed(ActionEvent e) {
            //contenu du champ texte
            String texte = champString.getText();

            // codez ici question 1 ( caractère à l'indice 8 )
            String q1;
            if (texte.length() >= 9){
                q1 = String.valueOf(texte.charAt(8));
            }
            else {
                q1 = "Trop court";
            }
            reponse1.setText(q1);
            // codez ici question 2 ( indice du premier e )
            int q2 = texte.indexOf('e');
            if (!(q2 == -1)){
                reponse2.setText(String.valueOf(q2));
            }
            else{
                reponse2.setText(String.valueOf("aucun 'e'"));
            }
            // codez ici question 3 ( indice du dernier e )
            int q3 = texte.lastIndexOf('e');
            if (!(q3 == -1)){
                reponse3.setText(String.valueOf(q3));
            }
            else{
                reponse3.setText(String.valueOf("aucun 'e'"));
            }
            // codez ici question 4 ( nombre de caractères de la phrase )
            int q4 = texte.length();
            reponse4.setText(String.valueOf(q4));
            // codez ici question 5 ( commence par une majuscule ) ( chercher dans classe Character )
            boolean q5 = Character.isUpperCase(texte.charAt(0));
            reponse5.setText(String.valueOf(q5));
            // codez ici question 6 ( nombre d'occurences d'un mot )
            String mot = champMot.getText();
            int q6 = 0;
            int longueurMot = mot.length();
            int longueurTexte = texte.length();
            for(int i = 0;i <= (longueurTexte - longueurMot); i++ ){
                if (texte.substring(i,i + longueurMot).equals(mot)){
                    q6++;
                }
            }

            reponse6.setText(String.valueOf(q6));
            

        }
	}
}

