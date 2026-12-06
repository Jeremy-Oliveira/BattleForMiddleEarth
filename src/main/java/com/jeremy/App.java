package com.jeremy;

import javax.swing.*;
import java.util.ArrayList;

public class App 
{
    static War war = new War();

    public static void main( String[] args )
    {
        //Change here if you want CONSOLE MODE or GUI MODE
        Mode gameMode = Mode.GUI;

        if (gameMode.equals(Mode.GUI)){
            SwingApp swingApp = new SwingApp(war);
        }else {
            war.beginWar();
        }

    }
}
