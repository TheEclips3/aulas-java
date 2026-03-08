/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.main;

/**
 *
 * @author Artur França
 */
public class Main {

    public static void main(String[] args) {
        Video vlc = new Video("filme",12345678,false);
        Video terror = new Video("filme TERROR",1235678,true);

        terror.AlternarPlay();
        vlc.AlternarPlay();
        System.out.println(terror.estaDandoPlay);
        System.out.println(vlc.estaDandoPlay);
    }
}
