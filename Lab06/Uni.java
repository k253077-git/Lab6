package Lab6;

class Person{
  public void dislay(){
      System.out.println("hello person");
    }
}
class Stud extends Person {
    public void disstud(){
        System.out.println("hello Student");
    }
}
class gradstud extends Stud{
    public void research(){
        System.out.println("Student research");
    }
}
public class Uni {
    static void main(String[] args) {
        gradstud s1= new gradstud();
        s1.dislay();
        s1.disstud();
        s1.research();
    }
}
