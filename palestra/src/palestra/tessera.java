/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package palestra;

/**
 *
 * @author lleshi.alessandro
 */
public class tessera {
    private double prezzoMensile;
    private int mesiValidita;
    
    public tessera(double prezzoMensile,int mesiValidita){
        this.prezzoMensile = prezzoMensile;
        this.mesiValidita = mesiValidita;
    }
    
    public double calcolaPrezzoTot(){
        return prezzoMensile * mesiValidita - this.calcolaScontoAnnuale();
    }
    
    public double calcolaScontoAnnuale(){
        if(mesiValidita >= 12){
            return prezzoMensile*mesiValidita * 20 / 100;
        }
        return 0;
    }
    
    
}
