package asg1.remotes;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface Search extends Remote {

    public String query(String username, String password)
            throws RemoteException;
}

/*
 * Assignment 1 - Java RMI (Remote Method Invocation)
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
 *    (Valid credentials: user1/pass1, user2/pass2, admin/admin123)
 */