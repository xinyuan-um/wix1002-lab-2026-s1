

//Write a program that store the table below in a binary file name coursename.dat.
//Then, ask the users to enter a course code. The program will display the course name
//from coursename.dat.


import java.io.*;
import java.util.*;

void main(){

    //array store table
    String[] codes = {"WXES1116", "WXES1115", "WXES1110", "WXES1112"};
    String[] names = {"Programming I", "Data Structure", "Operating System", "Computing Mathematics I"};

    //write in file
    try{
        ObjectOutputStream output = new ObjectOutputStream(new FileOutputStream("coursename.dat"));

        for (int i = 0; i < codes.length; i++){
            output.writeUTF(codes[i]);
            output.writeUTF(names[i]);
        }
        output.close();
    }
    catch (IOException e){
        System.out.println("Problem with file");
        return;
    }

    //User enter course code and display the course name
    Scanner scanner = new Scanner (System.in);

    System.out.print("Enter course code: ");
    String code = scanner.nextLine();

    try{
        ObjectInputStream input = new ObjectInputStream(new FileInputStream("coursename.dat"));

        boolean found = false;

        for (int i = 0; i < codes.length; i++){

            String coursecode = input.readUTF();
            String coursename = input.readUTF();

            if (code.equalsIgnoreCase(coursecode)){
                System.out.println("Course Name: " + coursename);
                found = true;
                break;
            }
        }

        if (!found){
            System.out.println("Course not found.");
        }
        input.close();
    }
    catch (IOException e){
        System.out.println("Problem with file");
        return;
    }

}