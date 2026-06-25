package lambdas;

public class RunnableLambdaExample {

    public static void main(String[] args) {

        Runnable runnable = new Runnable() {
            @Override
            public void run() {
                System.out.println("Inside Runnable 1");
            }
        };

        new Thread(runnable).start();


        Runnable runnableLamda = () -> {
            System.out.println("Inside Runnable 2");
        };

        new Thread(runnableLamda).start();

        Runnable runnableLamda1 = () -> System.out.println("Inside Runnable 3");
        new Thread(runnableLamda1).start();

        new Thread(() -> System.out.println("Inside Runnable 4")).start();
    }
}
