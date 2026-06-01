public class BasicCal {
//Attributes/Properties
int a = 10;
int b = 20;
int c;

//Static Methods
public void mul(){
    c = a*b;
    System.out.println("Mul="+c);
}
public void div(){
    c= a/b;
    System.out.println("Div="+c);
}

public static void main(String[] args) {
    BasicCal ABC = new BasicCal();
    ABC.mul();
    ABC.div();
    System.out.println(ABC.a);
}
}
