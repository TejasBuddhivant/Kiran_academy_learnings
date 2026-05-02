package com.ContryDaoRevision;

import java.io.FileInputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Properties;

class CountryDAO implements CountryInterfaceDao {

        

        Connection conn;
        PreparedStatement ps;
        ResultSet rs;

    public void DoConnection() {

        try {

            FileInputStream fis = new FileInputStream("db.properties");

            Properties p = new Properties();
            p.load(fis);

            String driver = p.getProperty("driver");
            String url = p.getProperty("url");
            String username = p.getProperty("username");
            String password = p.getProperty("password");

            Class.forName(driver);

            conn = DriverManager.getConnection(url, username, password);

        } catch (Exception e) {
            System.out.println(e);
        }
    }


    @Override
        public void insertCountry(Country c) {

            try {
                DoConnection();

                String query = "insert into country(name,capital,language,currency,population,no_of_state) values(?,?,?,?,?,?)";

                ps = conn.prepareStatement(query);

                ps.setString(1, c.getName());
                ps.setString(2, c.getCapital());
                ps.setString(3, c.getLanguage());
                ps.setString(4, c.getCurrency());
                ps.setDouble(5, c.getPopulation());
                ps.setInt(6, c.getNoOfState());

                int i = ps.executeUpdate();

                if (i > 0)
                    System.out.println("Country Inserted Successfully...");

            } catch (Exception e) {
                System.out.println(e);
            }
        }

        @Override
        public void showAllCountry() {

            try {
                DoConnection();

                String query = "select * from country";
                ps = conn.prepareStatement(query);
                rs = ps.executeQuery();

                while (rs.next()) {
                    System.out.println(
                            rs.getInt(1) + " | " +
                                    rs.getString(2) + " | " +
                                    rs.getString(3) + " | " +
                                    rs.getString(4) + " | " +
                                    rs.getString(5) + " | " +
                                    rs.getDouble(6) + " | " +
                                    rs.getInt(7));
                }

            } catch (Exception e) {
                System.out.println(e);
            }
        }

        @Override
        public void searchCountry(int id) {

            try {
                DoConnection();

                String query = "select * from country where id=?";
                ps = conn.prepareStatement(query);
                ps.setInt(1, id);

                rs = ps.executeQuery();

                if (rs.next()) {
                    System.out.println(
                            rs.getInt(1) + " | " +
                                    rs.getString(2) + " | " +
                                    rs.getString(3) + " | " +
                                    rs.getString(4) + " | " +
                                    rs.getString(5) + " | " +
                                    rs.getDouble(6) + " | " +
                                    rs.getInt(7));
                } else {
                    System.out.println("Record Not Found...");
                }

            } catch (Exception e) {
                System.out.println(e);
            }
        }

        @Override
        public void updateCountry(int id, String name) {

            try {
                DoConnection();

                String query = "update country set name=? where id=?";
                ps = conn.prepareStatement(query);

                ps.setString(1, name);
                ps.setInt(2, id);

                int i = ps.executeUpdate();

                if (i > 0)
                    System.out.println("Country Updated...");

            } catch (Exception e) {
                System.out.println(e);
            }
        }

        @Override
        public void deleteCountry(int id) {

            try {
                DoConnection();

                String query = "delete from country where id=?";
                ps = conn.prepareStatement(query);

                ps.setInt(1, id);

                int i = ps.executeUpdate();

                if (i > 0)
                    System.out.println("Country Deleted...");

            } catch (Exception e) {
                System.out.println(e);
            }
        }
    }

