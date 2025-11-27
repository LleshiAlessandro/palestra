/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package palestra;

/**
 *
 * @author lleshi.alessandro
 */
public class abbonamentoPremium extends tessera{
    private int bonus;

    public abbonamentoPremium(int bonus, double prezzoMensile, int mesiValidita) {
        super(prezzoMensile, mesiValidita);
        this.bonus = bonus;
    }
    
    
}
