import java.io.*;
import java.net.*;
import java.util.*;

public class NameServer {
    public static void main(String[] args) throws Exception {

        HashMap<String,String> dns = new HashMap<>();
        dns.put("google.com", "142.250.193.78");
        dns.put("gmail.com", "142.250.193.101");
        dns.put("youtube.com", "142.250.183.14");

        ServerSocket ss = new ServerSocket(5000);
        System.out.println("Name Server Started...");

        Socket s = ss.accept();

        BufferedReader in = new BufferedReader(
                new InputStreamReader(s.getInputStream()));
        PrintWriter out = new PrintWriter(s.getOutputStream(), true);

        String host = in.readLine();

        if (dns.containsKey(host))
            out.println(dns.get(host));
        else
            out.println("Host Not Found");

        s.close();
        ss.close();
    }
}
