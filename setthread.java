class NameThread extends Thread {

    public void run() {
        System.out.println("Thread Name: " + Thread.currentThread().getName());
    }

    public static void main(String[] args) {
        NameThread t = new NameThread();
        t.setName("MyThread");
        t.start();
    }
}