package extendsthreadclass;

public class DemoThread extends Thread {

    public DemoThread() {
        start(); // it will start the thread
    }

    @Override
    public void run() { // it will start running the thread
        try {
            System.out.println("Part1 - printing numbers in ascending order 1-10");
            for (int i = 1; i <= 10; i++) {
                System.out.println("i is : " + i);
                Thread.sleep(1);// this will make thread to sleep for 1ms = 0.001s
            }
        } catch (Exception e){
            System.out.println("exception occurred : "+e.getMessage()+"---"+e.getClass());
        }
    }
}
