/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package VIEW;

import java.io.File;

/**
 *
 * @author operador
 */
public class FileDiretorio {
    public static void main(String[] args){
    File file = new File("folder");
    boolean mkdir = file.mkdir();
    System.out.println("Pasta Criada" +mkdir); 
    }
}