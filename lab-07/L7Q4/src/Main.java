// Write a program that display the number of characters,
// words and lines in a text file.
//Assume that each word is separated by one space character.

import java.util.*;
import java.io.*;

void main(){

    try{
        Scanner in = new Scanner(new FileInputStream("course.txt"));

        //counters
        int characters = 0;
        int words = 0;
        int lines = 0;

        while (in.hasNextLine()){
            String line = in.nextLine();

            lines++; //count lines
            characters += line.length(); // characters

            //count words
            if (!line.isEmpty()){
                words++;

                for (int i = 0; i < line.length(); i++){

                    if (line.charAt(i) == ' '){
                        words ++;
                    }
                }
            }
        }

        in.close();

        System.out.println(lines + " lines");
        System.out.println(characters + " characters.");
        System.out.println(words + " words");

    } catch (FileNotFoundException e) {
        System.out.println("File not found");
    }
}