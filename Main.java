package org.uob.a4;

import java.io.*;
import java.util.Scanner;

/**
 * Entry point for the Stock Terminal program.
 * Handles user input and command execution via the {@code Terminal} class.
 */
public class Main {
    public static Terminal terminal;

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        terminal = new Terminal();
        while(true){
            String input = scanner.nextLine();
            if(input.equals("end"))
                break;
            System.out.println(enterCommand(input));
        }
        System.out.println("Simulation ended");
    }

    public static String enterCommand(String command){
        String[] parts = command.split("\\s+");
        String[] str = new String[3];
        str[1]="";str[2]="";
        for(int i = 0 ; i<parts.length;i++)
            str[i]=parts[i];
        return terminal.executeCommand(str);
    }
   
}