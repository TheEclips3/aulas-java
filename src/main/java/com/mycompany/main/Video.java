/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.main;
/**
 *
 * @author Artur França
 */
public class Video {
    public String titulo;
    public int duracao;
    public boolean estaDandoPlay;

    public Video(String titulo,int duracao,boolean estaDandoPlay){
        this.titulo = titulo;
        this.duracao = duracao;
        this.estaDandoPlay = estaDandoPlay;
    }
    public void AlternarPlay(){
        this.estaDandoPlay  = !estaDandoPlay;
    }
}
 
         