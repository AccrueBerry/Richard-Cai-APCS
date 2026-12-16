import java.net.SocketImpl;
import java.net.SocketPermission;
import java.util.Scanner;

public class Main {
    public static void Main (String [] args){
        ChatBot cb1 = new ChatBot();
        cb1.interact();
        Scanner scan = new Scanner(System.in);
    }
}