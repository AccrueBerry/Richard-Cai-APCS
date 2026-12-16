import java.net.SocketImpl;
import java.net.SocketPermission;
import java.util.Scanner;

public class ChatBot {
    private String name;
    private String personality;
    private int age;
    private int malice;

    public ChatBot() {
        this.name = "Michael";
        this.personality = "jubilant";
        this.age = 60;
        this.malice = 1;
    }

    public ChatBot(String name, String personality, int age, int malice) {
        this.name = name;
        this.personality = personality;
        this.age = age;
        this.malice = malice;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPersonality() {
        return this.personality;
    }

    public void setPersonality(String personality) {
        this.personality = personality;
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
            ", personality='" + getPersonality() + "'" +
            ", age='" + getAge() + "'" +
            ", malice='" + getMalice() + "'" +
            "}";
    }

    public void converse(){
        System.out.println("");
    }
    @Override
    public String toString() {
        return "{" +
            " name='" + getName() + "'" +
            ", personality='" + getPersonality() + "'" +
            ", age='" + getAge() + "'" +
            ", malice='" + getMalice() + "'" +
            "}";
    }

}