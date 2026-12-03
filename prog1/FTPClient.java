import java.util.*;
import java.net.Socket;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;

public class FTPClient {
    public static void main(String[] args) throws Exception {

        Socket s = new Socket("localhost", 5000);

        BufferedReader in = new BufferedReader(
                new InputStreamReader(s.getInputStream()));
        PrintWriter out = new PrintWriter(s.getOutputStream(), true);

        Scanner sc = new Scanner(System.in);

        System.out.print("Username: ");
        out.println(sc.nextLine());

        System.out.print("Password: ");
        out.println(sc.nextLine());

        if (in.readLine().equals("FAILED")) {
            System.out.println("Login Failed");
            return;
        }

        while (true) {
            System.out.println("1.List 2.Download 3.Upload 4.Exit");
            int ch = sc.nextInt();
            sc.nextLine();

            if (ch == 1) out.println("LIST");
            else if (ch == 2) out.println("DOWNLOAD");
            else if (ch == 3) out.println("UPLOAD");
            else {
                out.println("EXIT");
                break;
            }

            if (ch != 4)
                System.out.println(in.readLine());
        }

        s.close();
    }
}
