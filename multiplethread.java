class MessageThread extends Thread {

    public void run() {
        System.out.println("Hello from thread");
    }

    public static void main(String[] args) {
        for(int i=0;i<3;i++) {
            new MessageThread().start();
        }
    }
}