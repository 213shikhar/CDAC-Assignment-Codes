import java.io.*;

class First{
    public void display(String msg){
    try{
      FileReader f= new FileReader(msg);
      //System.out.print ("["+msg);
      int h;
      
      do{
        h = f.read();
        System.out.print((char)h);
        Thread.sleep(100);
      }while( h!=-1);
    }
    catch(Exception e){
      e.printStackTrace();
    }
    //System.out.println ("]");
    }
}

class Second extends Thread {
    String msg;
    First fobj;
    Second (First fp, String str){
      fobj = fp;
      msg = str;
      start();
    }
    
    // public void run(){  // without synchronized
    // fobj.display(msg);
    // }

    // AFTER SYNCHRONIZED
    public void run(){
      synchronized(fobj){
        fobj.display(msg);
      }
    }
}

public class Syncro{
    public static void main (String[] args){
    First fnew = new First();
    Second ss = new Second( fnew, "Syncro.java");
    Second ss1= new Second (fnew,"one.java");
    }
}