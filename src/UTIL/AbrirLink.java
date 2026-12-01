/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UTIL;

import java.awt.Desktop;
import java.net.URI;

/**
 *
 * @author operador
 */
public class AbrirLink {
public static void main(String[] args) {
        try{

    URI link = new URI("https://docs.google.com/presentation/d/1Q7zdhHSnnZKd6heFEGUbwX_w_JndWxuIHXvtzaLB7oc/edit?usp=sharing");
          Desktop.getDesktop().browse(link);
    }catch(Exception erro){
            System.out.println(erro);
        }
    }

}
