class FileReaderWriter{

    private final String fileName;
    
    // constructor
    public FileReaderWriter(String fileName){
        this.fileName = fileName;
        System.out.println("File Handler created for: " + fileName);
    }

    public void write(String threadName, String data){
        try{
            System.out.println(threadName + " [WRITE] -> Starting write operation.");
            System.out.println(threadName + " [WRITE] -> Writing data: '" + data + "' to " + fileName + ".");
            Thread.sleep(500);
            System.out.println(threadName + " [WRITE] -> Write operation complete.");
        }
        catch (InterruptedException e) {}
    }
 
    public void read(String threadName){
        try {
            System.out.println(threadName + " [READ]  -> Starting read operation.");
            System.out.println(threadName + " [READ]  -> Reading data from " + fileName + "...");
         
            Thread.sleep(300);
            System.out.println(threadName + " [READ]  -> Read operation complete.");
        }
        catch (InterruptedException e) {}
    }
}

class TestThread extends Thread {
    private final FileReaderWriter fileReaderWriter;
    private final String threadName;
    private final String writeData;

    // constructors
    public TestThread(String threadName, FileReaderWriter fileReaderWriter, String writeData) {
        super(threadName); // Set thread name
        this.threadName = threadName;
        this.fileReaderWriter = fileReaderWriter;
        this.writeData = writeData;
    }

    @Override
    public void run(){
        fileReaderWriter.write(threadName, writeData);
        fileReaderWriter.read(threadName);
        System.out.println(threadName + " has finished its tasks.");
    }
}

public class ThreadsExample{
    public static void main(String[] args) {
        FileReaderWriter sharedFileHandler = new FileReaderWriter("my_log.txt");
        TestThread thread1 = new TestThread("Thread-1", sharedFileHandler, "Data from T1");
        TestThread thread2 = new TestThread("Thread-2", sharedFileHandler, "Data from T2");

        thread1.start();
        thread2.start();
        try {
            thread1.join();
            thread2.join();
        }
        catch (InterruptedException e) {}
    }
}