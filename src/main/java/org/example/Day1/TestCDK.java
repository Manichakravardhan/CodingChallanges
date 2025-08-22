package org.example.Day1;



//even and odd
//even coming first

//odd numbers
//using threads

//thread

//

public class TestCDK implements  Runnable{

    public static void main(String[] args) {
        Thread t1= new Thread(new TestCDK());
        //Thread t2 = new Thread(new TestCDK());

        t1.start();
        //t2.start();

    }

    @Override
    public synchronized void run() {
        for(int i=0;i<100;i++) {
            if(i%2 == 0) {
               System.out.println("Printing even" + i);
            } else {
                System.out.println("Printing odd" + i);
            }
        }
    }
}
