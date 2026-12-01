/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAL;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import java.sql.*;

public class ModuloConexao {

    
    /*
        String driver = "org.postgresql.Driver";
        String user = "njspwbtzjyxhzj";
        String password = "8e37b4de9d3c64a20806036b19c6ce9ee6210da8c79291ed07d21d3c0709bc47";
        String url = "postgres://njspwbtzjyxhzj:8e37b4de9d3c64a20806036b19c6ce9ee6210da8c79291ed07d21d3c0709bc47@ec2-52-203-27-62.compute-1.amazonaws.com:5432/d98j9f6lk55npf";
    */ 
  
    
    public static Connection conector() {
        java.sql.Connection conexao = null;
 
 // *************INICIO COMUNICAÇÃO LOCAL *********************************************        
// chamar driver JDBC    BD local  XAMPP OU WORKBEANCH
       String driver = "com.mysql.cj.jdbc.Driver";
       // Armazena informações do 
        String url = "jdbc:mysql://localhost:3306/compras1";
        String user = "root";
        String password = "";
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
            conexao = DriverManager.getConnection(url, user, password);
            return conexao;
            //shift + Alt + F / indentar
        } catch (Exception e) {
            // a linha abaixo serve para mostrar o erro do servidor
            //System.out.println(e);    
            return null;
        }

 
    } 
}
