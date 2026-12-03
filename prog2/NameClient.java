import java.io.*;
import java.net.*;
import java.util.*;

public class NameClient {
    public static void main(String[] args) throws Exception {

        Socket s = new Socket("localhost", 5000);

        BufferedReader in = new BufferedReader(
                new InputStreamReader(s.getInputStream()));
        PrintWriter out = new PrintWriter(s.getOutputStream(), true);

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Host Name: ");
        out.println(sc.nextLine());

        System.out.println("IP Address: " + in.readLine());

        s.close();
    }
}