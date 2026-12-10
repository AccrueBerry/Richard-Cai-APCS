import java.util.scanner;
import java.util.Random;
public class RockPaperScissors.java{
    public static void main (String [] args) {
        String cChoice = getComputerChoice();
        String uChoice = getUserChoice();
        determineWinner(cChoice, uChoice);
  }
    public static String getComputerChoice() {
        int randNum=Math.random(1,3);
        return (randNum==1) ? "rock" : ((randNum==2) ? "paper" : "scissors");
  }
    public static String getUserChoice() {
        Scanner scan = new Scanner(System.in);
        return scan.nextLine();
  }
    public static void determineWinner(String c, String u) {
        String result = "";
        if c.equals(u){
            result = "draw";
        } else if ((c.equals("scissor") && u.equals("paper"))||
                 (c.equals("rock") && u.equals("scissors"))||
                 (c.equals("paper") && u.equals("rock"))) {
            result="loose"; 
        } else {
            result="win";
        }
  }

}
