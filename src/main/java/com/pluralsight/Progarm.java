package com.pluralsight;


import com.pluralsight.userinterface.UserInterface;

import java.sql.SQLException;

public class Progarm {
    public static void main(String[] args) throws SQLException {

        UserInterface ui = new UserInterface();
        ui.start();


    }
}