/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAL;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;

public class ModuloConexao1 {

    /*
        String driver = "org.postgresql.Driver";
        String user = "njspwbtzjyxhzj";
        String password = "8e37b4de9d3c64a20806036b19c6ce9ee6210da8c79291ed07d21d3c0709bc47";
        String url = "postgres://njspwbtzjyxhzj:8e37b4de9d3c64a20806036b19c6ce9ee6210da8c79291ed07d21d3c0709bc47@ec2-52-203-27-62.compute-1.amazonaws.com:5432/d98j9f6lk55npf";
     */
    public static Connection conector() {
        java.sql.Connection conexao1 = null;

        // *************INICIO COMUNICAÇÃO LOCAL *********************************************        
// chamar driver JDBC    BD local  XAMPP OU WORKBEANCH
        String driver = "com.mysql.cj.jdbc.Driver";
        // Armazena informações do 
          JOptionPane.showMessageDialog(null, "Entre com as configurações do BD hospedado no servidor.","Banco de dados",JOptionPane.PLAIN_MESSAGE);
          var  url1 = JOptionPane.showInputDialog("Digite a URL do servidor ");
          var  user1 = JOptionPane.showInputDialog("Digite o usuário ");
          var password1 = JOptionPane.showInputDialog("Digite a senha");
          
          var ur = ("URL do servidor :");
          var us = ("User :");
          var se = ("Senha :");
          JOptionPane.showMessageDialog(null,""+ur+'"'+url1+"\n"+us+""+user1+"\n"+se+""+password1+"", "Informações fornecidas", JOptionPane.YES_OPTION);
// **************FIM  COMUNICAÇÃO LOCAL********************************************

        /*       
// *************INICIO COMUNICAÇÃO NA NUVEM  HEROKU **********
       String driver = "org.postgresql.Driver";
       
       // Armazena informações do 
        String url = "jdbc:postgres://njspwbtzjyxhzj:8e37b4de9d3c64a20806036b19c6ce9ee6210da8c79291ed07d21d3c0709bc47@ec2-52-203-27-62.compute-1.amazonaws.com:5432/d98j9f6lk55npf:5432/d98j9f6lk55npf";
        String user = "njspwbtzjyxhzj";
        String password = "8e37b4de9d3c64a20806036b19c6ce9ee6210da8c79291ed07d21d3c0709bc47";   
   // *************FIM COMUNICAÇÃO NA NUVEM  **********     
         */
        // Estabelecendo conexao com o BD
        
        
        
        try {
            
            
            Class.forName(driver);
            conexao1 = DriverManager.getConnection(url1, user1, password1);
            return conexao1;
            //shift + Alt + F / indentar
            
            

        } catch (Exception e) 
        
        
        {
            // a linha abaixo serve para mostrar o erro do servidor
            System.out.println(e);

            //return null;
            // Armazena informações do 
           
        }
        return null;

        }
        
    
}
   
