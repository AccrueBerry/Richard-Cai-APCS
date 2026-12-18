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

    public ChatBot(String name, int age, int malice) {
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
        Scanner scan = new Scanner(System.in);
        String greeting = "";
        if (malice < 50){
            if (age < 10){
                greeting = "Hey there sir, my name is "+name+". what is your name?";
            }else if (age < 50){
                greeting = "Hello there, the name's "+name+". What's your's?";
            }else{
                greeting = "Howdy kiddo! My name is "+name+". What about you?";
            }
        }else{
            if (age < 10){
                greeting = "Hey there unc, the name's "+name+", what's your name?";
            }
            else if (age <50){
                greeting = "My name is "+name+", what's yours?";
            }
            else{
                greeting = "Who told you you could fish here? This aint no state property, this is private property! Let me get your name so I can tell Finny down at the station.";
            }
            
        }
        System.out.println(greeting);
        String userName = scan.nextLine();
        if (malice < 80){
            System.out.println("Well, "+userName+", what would you like to talk about?");
        }else{
            System.out.println("So what're you gonna to talk about?");
        }

        for (int i = 0;i<100;i++){
            String response = "";
            String userInput = scan.nextLine();
            String userInputUpper = userInput.toUpperCase();
            if (userInputUpper.indexOf("CAT")>=0){
                if (malice > 70){
                    response = "I Hate cats, they are the worst! their disgusting, grippy paws and their horrible, rash-inducing fur makes them intolerable!";
                }else{
                    response = "I love cats! They are so cute! I wish I could hold one but I am very allergic.";
                }
            }else if (userInputUpper.indexOf("DOG")>=0){
                if (malice > 70){
                    response = "I Hate dogs, they are the worst! They are stink, dirty, and they use the restroom wherever! Their barking always interrupts my sleep and I can't understand when I tell them off on it!";
                }else{
                    response = "I love dogs! They are so cute! They are called man's best friend for a reason after all.";
                }
            }else if (userInputUpper.indexOf("SCHOOL")>=0){
                if (age < 24){
                    response = "i hate school, it takes all the joy out of my life.";
                }else{
                    response = "stay in school "+name+", it matters more than you think.";
                }
            }else if (userInputUpper.indexOf("SLEEP")>=0){
                if (age < 30){
                    response = "I can't sleep nowadays, I scroll on my phone till 4 am before i can even begin to drift off.";
                }else{
                    response = "Good sleep is what keeps me active, so I try to get as much as I can.";
                }
            }else if (userInputUpper.equals("")){
                if (malice<60){
                    response = "I don't quite understand, "+userName+". would you care to elaborate?";csjslkf
                }else{
                    response = "Can you say something normal?";
                }
            }

            System.out.println(response);
            System.out.println("what else would you like to talk about?");
        }
    }
    @Override
    public String toString() {
        return "{" +
            " name='" + getName() + "'" +
            ", age='" + getAge() + "'" +
            ", malice='" + getMalice() + "'" +
            "}";
    }

}
