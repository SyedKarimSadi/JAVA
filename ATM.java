class Keyboard{
    public void getPinInput(){
        System.out.println("KeyPad: Pin Entered");
    }
}
class Screen{
    public void displayMessage(String msg){
        System.out.println("Screen: "+ msg);
    }
}
public class ATM {
    private Keyboard k=new Keyboard();          //composition
    private Screen s=new Screen();              //composition
    
    public void startTransection(){
        s.displayMessage("Welcome! Enter Your Pin");
        k.getPinInput();
    }
    public static void main(String args[]){
        ATM myAtm=new ATM();
        myAtm.startTransection();
    }
}
