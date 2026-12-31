//The code below is used to read the contents of a Web page. Write the contents of the
//Web page into a text file name index.htm.
//import java.util.Scanner;
//import java.net.URL;
//import java.io.InputStream;
//import java.net.URLConnection;
//…
// try {
// URL u = new URL("http://www.fsktm.um.edu.my");
// URLConnection cnn = u.openConnection();
// InputStream stream = cnn.getInputStream();
// Scanner in = new Scanner(stream);
//
// }
// catch (IOException e) {
// System.out.println("IO Error:" + e.getMessage());
// }


import java.util.Scanner;
import java.net.URL;
import java.io.InputStream;
import java.net.URLConnection;
import java.io.*;
import java.util.*;

void main(){

    try {
        URL u = URI.create("https://fsktm.um.edu.my").toURL();
        URLConnection cnn = u.openConnection();
        cnn.setConnectTimeout(10000);   // give up after 10 seconds instead of waiting forever
        cnn.setReadTimeout(10000);
        InputStream stream = cnn.getInputStream();
        Scanner in = new Scanner(stream);

        //write into file
        PrintWriter output = new PrintWriter (new FileOutputStream("index.htm"));

        int lines = 0;
        while (in.hasNextLine()){
            output.println(in.nextLine());
            lines++;
        }

        in.close();
        output.close();

        System.out.println(lines + " lines written into index.htm");

    }
    catch (IOException e) {
        System.out.println("IO Error:" + e.getMessage());
    }

}


