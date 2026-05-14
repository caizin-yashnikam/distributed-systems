package asg1.remotes;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.HashMap;
import java.util.Map;

public class SearchQuery extends UnicastRemoteObject
        implements Search {

    Map<String, String> users;

    public SearchQuery() throws RemoteException {

        super();

        users = new HashMap<>();

        users.put("user1", "pass1");
        users.put("user2", "pass2");
        users.put("admin", "admin123");
    }

    public String query(String username, String password)
            throws RemoteException {

        if (users.containsKey(username)) {

            if (users.get(username).equals(password)) {
                return "Welcome " + username;
            }
            else {
                return "Incorrect Password";
            }
        }

        return "User Not Found";
    }
}

/*
 * Assignment 1 - Java RMI | Server Implementation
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
 * Step 4: Run Client (Terminal 3)
 *    java asg1.client.ClientRequest
 */