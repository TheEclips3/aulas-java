/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ArCondicionado;

/**
 *
 * @author Artur França
 */
public class ArCondicionado {
    private int temperatura;
    public ArCondicionado(int temperaturaInicial){
        setTemperatura(temperaturaInicial);
    }
    public int getTemperatura(){
        return temperatura;
    }
    public void setTemperatura(int temperatura){
        if(temperatura<16){
            this.temperatura=16;
            System.out.println("o dispositivo nao opera abaixo de 16°");
        }else if(temperatura>28){
            this.temperatura=28;
            System.out.println("o dispositivo nao opera acima de 28°");
            System.out.println(temperatura);
        }else{this.temperatura = temperatura;}
    }
}
