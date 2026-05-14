package asg1.remotes;

import java.rmi.Naming;

public class SearchServer {

    public static void main(String[] args) {

        try {

            SearchQuery obj = new SearchQuery();

            Naming.rebind("rmi://localhost:1099/REMOTE_SEARCH", obj);

            System.out.println("Server Started...");
        }

        catch (Exception e) {

            System.out.println(e);
        }
    }
}

/*
 * Assignment 1 - Java RMI | Server Launcher
 *
 * BUILD & RUN STEPS (run from the parent directory containing 'asg1/'):
 *
 * Step 1: Compile all files
 *    javac asg1/remotes/*.java asg1/client/*.java
 *
 * Step 2: Start RMI Registry (Terminal 1)
 *    rmiregistry
 *
 * Step 3: Start this Server (Terminal 2)
 *    java asg1.remotes.SearchServer
 *
 * Step 4: Run Client (Terminal 3)
 *    java asg1.client.ClientRequest
 */