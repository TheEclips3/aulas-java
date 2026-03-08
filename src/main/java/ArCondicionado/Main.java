/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ArCondicionado;

/**
 *
 * @author Artur França
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        ArCondicionado Hitachi = new ArCondicionado(19);
        Hitachi.setTemperatura(12);
        System.out.println(Hitachi.getTemperatura());
    }
    
}
