//Write a program that read data from a binary file person.dat.
//(Please download the binary file from the Web site.)
//Then, display the name, age and gender (M – Male, F – Female)
//in ascending order sort by name.
//The structure of the binary file is as below:
//<intVariable-TotalNumberofRecord>
//<StringVariable-Name><IntVariable-Age><CharVariable-Gender>
//…
//2
//<StringVariable-Name><IntVariable-Age><CharVariable-Gender>

import java.util.*;
import java.io.*;

void main(){

    String[] names;
    int[] ages;
    char[]gender;

    try{
        ObjectInputStream in = new ObjectInputStream(new FileInputStream ("lab-07/Lab07/Lab07/person.dat"));

        int n = in.readInt();

        names = new String[n];
        ages = new int[n];
        gender = new char[n];

        for (int i = 0; i < n; i++){
            names[i] = in.readUTF();
            ages[i] = in.readInt();
            gender[i] = in.readChar();
        }
        in.close();
    } catch (IOException e) {
        System.out.println("Problem with file");
        return;
    }

    //sort name

    for (int i = 0; i < names.length -1; i++){
        for (int j = 0; j < names.length -1 -i; j++){
            if (names[j].compareTo(names[j+1]) > 0){
                String n = names[j]; names[j] = names[j+1]; names[j+1] = n;
                int a = ages[j]; ages[j] = ages[j + 1]; ages[j + 1] = a;
                char g = gender[j]; gender[j] = gender[j + 1]; gender[j + 1] = g;
            }

        }
    }

    System.out.printf("%-15s %4s  %s%n", "Name", "Age", "Gender");
    for (int i = 0; i < names.length; i++) {
        String genderT = gender[i] == 'M' ? "Male" : gender[i] == 'F' ? "Female" : "Unknown";
        System.out.printf("%-15s %4d  %s%n", names[i], ages[i], genderT);
    }
}
