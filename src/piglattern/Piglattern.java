/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package piglattern;
import javax.swing.*;
/**
 *
 * @author Contributor
 */
public class Piglattern {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
       String word = JOptionPane.showInputDialog(" Enter a word");
      int word2 = word.length();
       // System.out.println(word2);
     int ch = 0, temp;
        for (int j = 0; j < word.length(); j++) {
          int let =  word.charAt(j);
         
           temp = let + 1;
          char newch = (char) temp; 
              System.out.print(newch);
        }
       // System.out.println(word.length());
    }
    
}
