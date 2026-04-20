package com.pluralsight;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {
        Scanner myScanner = new Scanner(System.in);

        System.out.print("Enter the name of a story: ");
        String userInput = myScanner.nextLine();
        String fileName = "src/main/resources/" + userInput;
        try
        {
            FileReader fileReader = new FileReader(fileName);

            BufferedReader bufReader = new BufferedReader(fileReader);
            String input;
            int count = 0;
            while((input = bufReader.readLine()) != null)
            {
                count++;
                System.out.println(count + ". " + input);
            }
            bufReader.close();
        }
        catch(FileNotFoundException e)
        {
            System.err.println("I couldn't find that file named: " + userInput);
        }
        catch(IOException e)
        {
            System.err.println("BufReader could not read line");

        }

    }
}
