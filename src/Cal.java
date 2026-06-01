public class Cal {
//Attributes/Properties
int c;  

//Methods in the class
// Parametrize methods
public void mul(int a, int b){
    c = a*b;
    System.out.println("Mul="+c);
}
public void div(int a, int b){
    c= a/b;
    System.out.println("Div="+c);
}
public static void main(String[] args) {
    Cal c = new Cal();
    c.mul(10,20);
};
}
