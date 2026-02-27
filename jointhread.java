class JoinThread extends Thread {

    public void run() {
        for(int i=1;i<=3;i++)
            System.out.println("Child Thread");
    }

    public static void main(String[] args) throws Exception {
        JoinThread t = new JoinThread();
        t.start();
        t.join();

        System.out.println("Main Thread");
    }
}