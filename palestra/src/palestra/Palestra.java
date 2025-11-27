/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package palestra;

/**
 *
 * @author lleshi.alessandro
 */
public class Palestra {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        abbonamento t1 = new abbonamento(10, 50, 2);
        System.out.println(t1.calcolaPrezzoTot());

        
        
        abbonamentoPremium aP1 = new abbonamentoPremium (4, 70, 13);
        
        System.out.println(aP1.calcolaPrezzoTot());
        
    }
    
}
