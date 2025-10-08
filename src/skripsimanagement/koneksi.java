/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package skripsimanagement;

import com.mysql.jdbc.jdbc2.optional.MysqlDataSource;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class koneksi {
    static Connection conDB;
    
    public static Connection getKoneksi(){
        if (conDB==null){
            MysqlDataSource data = new MysqlDataSource();
            data.setDatabaseName("db_skripsi");
            data.setUser("root");
            data.setPassword("");
            
            try{
                conDB = data.getConnection();
                System.out.println("Connection Successful");
            }catch(SQLException e){
                System.out.println("Connection Failed: " + e.getMessage());
            }
        } 
        return conDB;
    }
    public static void main(String[] args) {
       getKoneksi();
    }
    
}
