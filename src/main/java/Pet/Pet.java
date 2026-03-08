/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pet;

/**
 *
 * @author Artur França
 */
public class Pet {
    private int fome;
    public Pet(int fomeInicial){
        setFome(fomeInicial);
    }
    public int getFome(){
        return fome;
    }
    public void setFome(int fome){
        if(fome<0){
            this.fome=0;
        }else if(fome>100){
            this.fome=100;
        }
        else{
            this.fome = fome;
        }
    }
    public void Alimentar(){
        setFome(fome-10);
        if(fome==0){
            System.out.println("animal satisfeito");
        }else{System.out.println("Animal "+fome+"% satisfeito");}
    }
}
