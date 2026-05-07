import ReverseModule.*;
import org.omg.CORBA.*;
import org.omg.CosNaming.*;
import java.util.Scanner;

class ReverseClient {
    public static void main(String args[]) {
        try {
            ORB orb = ORB.init(args, null);

            org.omg.CORBA.Object objRef = orb.resolve_initial_references("NameService");
            NamingContextExt ncRef = NamingContextExtHelper.narrow(objRef);

            Reverse obj = ReverseHelper.narrow(ncRef.resolve_str("Reverse"));

            Scanner sc = new Scanner(System.in);
            System.out.print("Enter string: ");
            String input = sc.nextLine();

            String result = obj.reverse_string(input);

            System.out.println("Reversed string: " + result);

        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }
}

/*
For Uppercase only change in impl:
public String toUpper(String str) {
        return str.toUpperCase();
    }


only javajdk 8
generate stubs and skeletons using idlj compiler: idlj -fall Reverse.idl
compile all java files: javac *.java ReverseModule/*.java
Start ORB: orbd -ORBInitialPort 1050

In new terminal , start server:
java ReverseServer -ORBInitialPort 1050 -ORBInitialHost localhost

In another terminal, start client:
java ReverseClient -ORBInitialPort 1050 -ORBInitialHost localhost

for 2 machines replace localhost with server IP address.
*/