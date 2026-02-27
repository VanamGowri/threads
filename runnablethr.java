class Thread2 implements Runnable {

    public void run() {
        System.out.println("Runnable thread running");
    }

    public static void main(String[] args) {
        Thread2 obj = new Thread2();
        Thread t = new Thread(obj);
        t.start();
    }
}