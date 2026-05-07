import java.rmi.*;
import java.util.Scanner;

public class Client{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        try{
            String serverURL = "rmi://192.168.29.218/Server";
            ServerIntf serInt = (ServerIntf) Naming.lookup(serverURL);

            System.out.println("Enter num1: ");
            double num1 = sc.nextDouble();

            System.out.println("Enter num2: ");
            double num2 = sc.nextDouble();

            System.out.println("Answer from Server: " + serInt.Addition(num1, num2));
        }
        catch(Exception e){
            System.out.println("Exception at Server: " + e.getMessage());
        }
    }
}

/*
javac *.java
rmiregistry
In new terminal, start server:
java Server
In another terminal, start client:
java Client

--
2machines:
Put these files in one folder:
Server.java, ServerImpl.java, ServerIntf.java
javac *.java
rmiregistry
new terminal and get ip address of server: ipconfig
java -Djava.rmi.server.hostname=192.168.x.x Server

in another machine:
client file and ServerIntf.java
and change url in client file
javac *.java
java Client
*/