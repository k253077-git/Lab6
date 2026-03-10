package Lab6;

class Emp{
    public void work(){
        System.out.println("Employee done work");
    }
}
class Manager extends Emp{
    public void manage(){
        System.out.println("Manager manages the team");
    }
}
public class Company {
    public static void main(String[] args) {
        Manager m1=new Manager();
        m1.work();
        m1.manage();
    }
}
