import java.net.SocketImpl;
import java.net.SocketPermission;
import java.util.Scanner;

public class ChatBot {
    private String name;
    private int age;
    private int malice;

    public ChatBot() {
        this.name = "Michael";
        this.age = 60;
        this.malice = 1;
    }

    public ChatBot(String name, String personality, int age, int malice) {
        this.name = name;
        this.age = age;
        this.malice = malice;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return this.age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getMalice() {
        return this.malice;
    }

    public void setMalice(int malice) {
        this.malice = malice;
    }
    
    public String checkSettings() {
        return "{" +
            " name='" + getName() + "'" +
            ", age='" + getAge() + "'" +
            ", malice='" + getMalice() + "'" +
            "}";
    }

    public void converse(){
        String greeting = (malice < 30) ? ((age < 10) ?  : (age < 25) ? : (age < 40) ? ("Hey, I'm "+ name +", nice to meet you!") : ("Hey kiddo! I'm "+ name +", how are you?") ) :  : ((malice < 70) ? () : ) ;
        System.out.println();
    @Override
    public String toString() {
        return "{" +
            " name='" + getName() + "'" +
            ", age='" + getAge() + "'" +
            ", malice='" + getMalice() + "'" +
            "}";
    }

}