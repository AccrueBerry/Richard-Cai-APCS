public class SkrammyClone {
   private String shirtColor;
   private boolean hadCoffee;
   private int bankBalance;
   private String mood;

   public SkrammyClone(){
      shirtColor="blue";
      hadCoffee=true;
      bankBalance=9999;
      mood="jubilous";
   }
   public SkrammyClone(String shirtColor, boolean hadCoffee, int bankBalance, String mood){
      this.shirtColor = shirtColor;
      this.hadCoffee = hadCoffee;
      this.bankBalance = bankBalance;
      this.mood = mood;
   }

   public String getShirtColor() {
      return this.shirtColor;
   }

   public void setShirtColor(String shirtColor) {
      this.shirtColor = shirtColor;
   }

   public boolean isHadCoffee() {
      return this.hadCoffee;
   }

   public boolean getHadCoffee() {
      return this.hadCoffee;
   }

   public void setHadCoffee(boolean hadCoffee) {
      this.hadCoffee = hadCoffee;
   }

   public int getBankBalance() {
      return this.bankBalance;
   }

   public void setBankBalance(int bankBalance) {
      this.bankBalance = bankBalance;
   }

   public String getMood() {
      return this.mood;
   }

   public void setMood(String mood) {
      this.mood = mood;
   }

   @Override
   public String toString() {
      return "{" +
         " skrammy's shirt is '" + getShirtColor() + "'" +
         ", did he have coffee?'" + isHadCoffee() + "'" +
         ", he's got $" + getBankBalance() + " in the bank" +
         ", and he is '" + getMood() + "' today." +
         "}";
   }
   
   
}
