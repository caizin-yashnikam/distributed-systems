package asg1.client;

import java.rmi.Naming;
import java.util.Scanner;
import asg1.remotes.Search;

public class ClientRequest {

    public static void main(String[] args) {

        try {

            Scanner sc = new Scanner(System.in);

            System.out.print("Enter Username: ");
            String username = sc.nextLine();

            System.out.print("Enter Password: ");
            String password = sc.nextLine();

            Search access = (Search)
                    Naming.lookup(
                            "rmi://localhost:1099/REMOTE_SEARCH");

            String result =
                    access.query(username, password);

            System.out.println(result);

            sc.close();
        }

        catch (Exception e) {

            System.out.println(e);
        }
    }
}

/*
 * Assignment 1 - Java RMI | Client
 *
 * BUILD & RUN STEPS (run from the parent directory containing 'asg1/'):
 *
 * Step 1: Compile all files
 *    javac asg1/remotes/*.java asg1/client/*.java
 *
 * Step 2: Start RMI Registry (Terminal 1)
 *    rmiregistry
 *
 * Step 3: Start Server (Terminal 2)
 *    java asg1.remotes.SearchServer
 *
 * Step 4: Run this Client (Terminal 3)
 *    java asg1.client.ClientRequest
 *    (Valid credentials: user1/pass1, user2/pass2, admin/admin123)
 */