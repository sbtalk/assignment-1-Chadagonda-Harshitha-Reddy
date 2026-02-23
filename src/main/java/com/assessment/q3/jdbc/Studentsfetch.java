package com.assessment.q3.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Studentsfetch {
    static void main() {
        try (
                Connection con = DriverManager.getConnection("jdbc:mariadb://localhost:3307/college","root","root");

                PreparedStatement ps = con.prepareStatement("INSERT INTO Student VALUES (?,?,?)");
        ){
            ps.setInt(1,1);
            ps.setString(2,"Harshitha");
            ps.setInt(3,85);
            ps.executeUpdate();

            ps.setInt(1,2);
            ps.setString(2,"aishwarya");
            ps.setInt(3,95);
            ps.executeUpdate();

            ps.setInt(1,3);
            ps.setString(2,"Neena");
            ps.setInt(3,45);
            ps.executeUpdate();

            ps.setInt(1,4);
            ps.setString(2,"Mounika");
            ps.setInt(3,35);
            ps.executeUpdate();

            ps.setInt(1,5);
            ps.setString(2,"Shreeya");
            ps.setInt(3,25);
            ps.executeUpdate();

            PreparedStatement pst2 = con.prepareStatement("select * from Student");
            ResultSet rs = pst2.executeQuery();

            System.out.println("Student Records:");
            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") +" "+ rs.getString("name")+ " "+rs.getInt("marks"));
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

