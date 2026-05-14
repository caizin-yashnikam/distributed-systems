package asg2.server;

import org.omg.CORBA.ORB;

import calculator_module.CalculatorPOA;

public class CalculatorImpl extends CalculatorPOA {
  
   private ORB orb;

   public void setORB(ORB orb_val) {
       orb = orb_val;
   }

   // implement add() method
   @Override
   public int add(int a, int b) {
       return a + b;
   }

   // implement subtract() method
   @Override
   public int subtract(int a, int b) {
       return a - b;
   }

   // implement multiply() method
   @Override
   public int multiply(int a, int b) {
       return a * b;
   }

   // implement divide() method
   @Override
   public int divide(int a, int b) {
       return a / b;
   }

   // implement shutdown() method
   @Override
   public void shutdown() {
       orb.shutdown(false);
   }

}


/*
 * Assignment 2 - CORBA Calculator | Server Implementation
 * NOTE: Requires JDK 8 (CORBA removed in JDK 11+)
 *
 * BUILD & RUN STEPS:
 *
 * Step 1: Generate stubs:   cd asg2 && idlj -fall calculator.idl && cd ..
 * Step 2: Compile:          javac asg2/calculator_module/*.java asg2/server/*.java asg2/client/*.java
 * Step 3: Naming Service:   orbd -ORBInitialPort 1050 -ORBInitialHost localhost
 * Step 4: Start Server:     java asg2.server.CalculatorServer -ORBInitialPort 1050 -ORBInitialHost localhost
 * Step 5: Run Client:       java asg2.client.CalculatorClient -ORBInitialPort 1050 -ORBInitialHost localhost
 */
