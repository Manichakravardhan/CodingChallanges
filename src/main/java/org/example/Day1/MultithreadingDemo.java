package org.example.Day1;

public class MultithreadingDemo implements Runnable{
    static int[] nums = new int[100];
    static int sum = 0;
    public static void main(String[] args) throws InterruptedException {

        for(int i=1;i< nums.length;i++) {
            nums[i] = i;
        }

        for(int i=0;i< nums.length/2;i++) {
            sum = sum + nums[i];
        }

        //System.out.println(sum);

        Thread thread = new Thread(new MultithreadingDemo());
        thread.start();

        thread.join();

        System.out.println(sum);
    }

    @Override
    public void run() {
        for(int i=nums.length/2;i< nums.length;i++) {
            sum = sum + nums[i];
        }
        //System.out.println(sum);
    }
}
