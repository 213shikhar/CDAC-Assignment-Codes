import java.util.Scanner;
abstract class Player{
    String pname;
    String pmobile;
    int pscore;

    Player(){   // no argument
        this.pname="unknown";
        this.pmobile="0000000000";
        this.pscore=0;
    }

    Player(String pn, String pm, int ps){   // parameteried constructor
        this.pname=pn;
        this.pmobile=pm;
        this.pscore=ps;
    }

    abstract int play();

    void display() {
        System.out.println("player name: " + pname);
        System.out.println("player mo. no.: " + pmobile);
        System.out.println("player score: " + pscore);
    }
}

class Player1 extends Player{
    Player1(){
        super();
    }

    Player1(String pn, String pm, int ps){
        super(pn, pm, ps);
    }

    @Override
    int play() {
        return pscore;
    }
}

class Player2 extends Player{
    Player2(){
        super();
    }
    
    Player2(String pn, String pm, int ps){
        super(pn, pm, ps);
    }

    @Override
    int play() {
        return pscore;
    }
}

public class FinalResult {
    static String compScore(Player1 p1, Player2 p2) {
        int p1score = p1.play();
        int p2score = p2.play();
        if (p1score > p2score) {
            return "Player1 Wins";
        } 
        else if (p2score > p1score) {
            return "Player2 Wins";
        } 
        else {
            return "Same Score";
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Player 1 details:");
        Player1 p1o2 = new Player1(sc.next(), sc.next(), sc.nextInt());

        System.out.println("\nEnter Player 2 details:");
        Player2 p2o2 = new Player2(sc.next(), sc.next(), sc.nextInt());
        
        System.out.println("\nPlayer 1 scores: "+p1o2.play());
        System.out.println("\nPlayer 2 scores: "+p2o2.play());
        
        System.out.println("\n"+compScore(p1o2, p2o2));
        sc.close();
    }
}
/*PS C:\Users\HP\Desktop\cdac java\Collections> java FinalResult      
Enter Player 1 details:
shikhar 1234509876 200

Enter Player 2 details:
devika 6543217890 250

Player 1 scores: 200

Player 2 scores: 250

Player2 Wins */