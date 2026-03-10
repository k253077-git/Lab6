package Lab6;

import org.w3c.dom.ls.LSOutput;

class Acc{
    double balance;
    Acc(double balance){
        this.balance=balance;
    }
}
class Saving extends Acc{
    Saving(double balance){
        super(balance);
    }
}
class premium extends Saving{
    premium(double balance) {
        super(balance);
    }
    void calc() {
        double interest = balance * 0.7;
        int balance = (int) interest;
        System.out.println("integer balance: "+balance);
    }

}
public class Bank {
    static void main(String[] args) {
       premium p=new premium(5050.50);
       p.calc();
    }
}
