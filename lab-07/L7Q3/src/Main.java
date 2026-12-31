//Write the statements that replace each line of a text file with its reverse and save it to
//a new text file name reverse.txt.

import java.util.*;
import java.io.*;

void main(){

    try{
        Scanner in = new Scanner(new FileInputStream("course.txt"));
        PrintWriter out = new PrintWriter(new FileOutputStream("reverse.txt"));

        while (in.hasNextLine()){

            String line = in.nextLine();
            for (int i = line.length() - 1; i >= 0; i--) {
                out.print(line.charAt(i));
            }
        out.println();
        }

        in.close();
        out.close();
    }
    catch (IOException e){
        System.out.println("Problem with file");
    }
}