/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Elevador;

/**
 *
 * @author Artur França
 */
public class Elevador {
    int andarAtual,totalAndares;
    String frase;
    public Elevador(int andarAtual,int totalAndares){
        this.andarAtual = andarAtual;
        this.totalAndares = totalAndares;
    }
    public void Subir(){ 
        if(andarAtual < totalAndares){
        andarAtual++;
        frase = String.format("Andar atual: %d", andarAtual);
            System.out.println(frase);
        }
        else{ 
            System.out.println("ultimo andar atingido");
        }
                }
        public void Descer(){ 
        if(andarAtual > 0){
        andarAtual--;
        frase = String.format("Andar atual: %d", andarAtual);
            System.out.println(frase);
        }
        else{ 
            System.out.println("terreo atingido");
        }
                }
}