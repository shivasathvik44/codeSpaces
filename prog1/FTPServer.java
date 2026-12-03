import java.io.*;
import java.net.*;
import java.net.Socket;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;

public class FTPServer {
    public static void main(String[] args) throws Exception {
        ServerSocket ss = new ServerSocket(5000);
        Socket s = ss.accept();

        BufferedReader in = new BufferedReader(
                new InputStreamReader(s.getInputStream()));
        PrintWriter out = new PrintWriter(s.getOutputStream(), true);

        String user = in.readLine();
        String pass = in.readLine();

        if (user.equals("admin") && pass.equals("1234"))
            out.println("SUCCESS");
        else {
            out.println("FAILED");
            return;
        }

        while (true) {
            String cmd = in.readLine();

            if (cmd.equals("LIST"))
                out.println("file1.txt,file2.txt");

            else if (cmd.equals("DOWNLOAD"))
                out.println("File Downloaded");

            else if (cmd.equals("UPLOAD"))
                out.println("File Uploaded");

            else if (cmd.equals("EXIT"))
                break;
        }

        s.close();
        ss.close();
    }
}
