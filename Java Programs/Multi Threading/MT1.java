public class MT1 {
    public static void main(String[] args) throws InterruptedException{
        Thread t = new Thread(()->{
            try{
                for(int i=0; i<5; i++){
                    System.out.println("My message");
                    Thread.sleep(500);
                }
            }
            catch(Exception e){
                System.out.println("Thread exception");
            }
        }, "DemoThread");

        // implementing methods -> info before starting the thread
        System.out.println("\nBEFORE START");

        System.out.println("Name: "+ t.getName());
        System.out.println("ID: "+ t.getId());  // 5 by default of main()
        System.out.println("Is Alive: "+t.isAlive());
        System.out.println("Priority: "+ t.getPriority());
        System.out.println("Is Daemon: "+ t.isDaemon());
        System.out.println("State: "+ t.getState());

        // setting priority and starting thread
        t.setPriority(Thread.MAX_PRIORITY);
        t.start();
        
            // Information after starting the thread
        System.out.println("\nAFTER START");

        System.out.println("Name: "+ t.getName());
        System.out.println("ID: "+ t.getId());
        System.out.println("Is Alive: "+t.isAlive());
        System.out.println("Priority: "+ t.getPriority());
        System.out.println("Is Daemon: "+ t.isDaemon());
        System.out.println("State: "+t.getState());
        
        t.join(); // wait for thread to finish
        
        // Information after thread is finished
        System.out.println();
        System.out.println("\nAFTER JOIN");

        System.out.println("Name: "+ t.getName());
        System.out.println("ID: "+ t.getId());  // 5 by default of main()
        System.out.println("Is Alive: "+t.isAlive());
        System.out.println("Priority: "+ t.getPriority());
        System.out.println("Is Daemon: "+ t.isDaemon());
        System.out.println("State: "+ t.getState());
    }
}
/*PS C:\Users\shikh\Desktop\CDAC\Java\Java Programs\Multi Threading> java MT1      

BEFORE START
Name: DemoThread
ID: 26
Is Alive: false
Priority: 5
Is Daemon: false
State: NEW

AFTER START
Name: DemoThread
My message
ID: 26
Is Alive: true
Priority: 10
Is Daemon: false
State: TIMED_WAITING
My message
My message
My message
My message


AFTER JOIN
Name: DemoThread
ID: 26
Is Alive: false
Priority: 10
Is Daemon: false2
State: TERMINATED */