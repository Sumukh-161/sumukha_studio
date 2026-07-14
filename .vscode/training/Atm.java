public class Atm {
    Atm(){
        System.out.println("Welcome to SJBIT Campus Atm");
    }
    Atm(int number){
        this();
        System.out.println(" 1. Withdrawal Options");
    }s
    Atm(String text){
        this(18);
        System.out.println(" 2. Balance Enquiry");
    }
    Atm(double d){
        this("Anakin");
        System.out.println(" 3. Statement");
    }
    Atm(float f){
        this(8.592);
        System.out.println(" 4. Deposit");
    }
    public static void main(String[] args) {
        new Atm(3.14f);
    }

}