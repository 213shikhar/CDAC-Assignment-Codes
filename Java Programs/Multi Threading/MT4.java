public class MT4 {
    static void even(){
        try{
            Thread.sleep(2000);
        }
        catch(Exception e){}
        System.out.println("Even: 2, 4, 6, 7, 8, 10");
    
    }
    static void odd(){
        try{
            Thread.sleep(2000);
        }
        catch(Exception e){}
        System.out.println("Odd: 1, 3, 5, 7, 9");
    }
    public static void main(String[] args) throws InterruptedException {
        Thread te = new Thread(()->{
            MT4.even();
        });

        Thread to = new Thread(()->{
            MT4.odd();
        });

        // starting the methods
        te.start();
        te.join();  // wait until the first thread is completed
        to.start();
    }
}
/*s\shikh\Desktop\CDAC\Java\Java Programs\Multi Threading\" ; if ($?) { javac MT4.java } ; if ($?) { java MT4 }
Even: 2, 4, 6, 7, 8, 10
Odd: 1, 3, 5, 7, 9 */
