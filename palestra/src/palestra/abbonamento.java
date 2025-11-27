/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package palestra;

/**
 *
 * @author lleshi.alessandro
 */
public class abbonamento extends tessera{
    private int numMaxMacchine;
    
    public abbonamento(int nM,double prezzoMensile,int mesiValidita){
        super(prezzoMensile, mesiValidita);//significa passa questi parametri al costruttore della classe superiore(la padre)
        this.numMaxMacchine = nM;
    }
    
}
