import java.io.*;
import java.util.Scanner;

class FileReaderTask implements Runnable{
    FileReaderService service;
    String filename;

    FileReaderTask(FileReaderService service, String filename){
        this.service = service;
        this.filename = filename;
    }

    @Override
    public void run(){
        service.fileread(filename);
    }
}

class FileReaderService {
    void fileread(String filename){
        System.out.println(Thread.currentThread().getName() + " reading file: " + filename);
        try (Scanner sc = new Scanner(new File(filename))){
            while(sc.hasNext()){

            }
        }  
        catch(Exception e){}
    }
}
public class MT6 {
    public static void main(String[] args) {
        
    }
}
