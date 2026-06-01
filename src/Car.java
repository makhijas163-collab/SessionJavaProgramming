public class Car {
String Name = "Honda Amaze";
String Color= "Red";
int seats = 5;
String Type = "Sedan";
public void drive(){
    System.out.println("Car is Driving");
}
public void horn(){
    System.out.println("Car is Honking");
}
public void stop(){
    System.out.println("Car is stopped");
}
public static void main(String[] args) {
    Car Honda = new Car();
    System.out.println(Honda.Name);
    System.out.println(Honda.Color);
    System.out.println(Honda.seats);
    System.out.println(Honda.Type);
    Honda.drive();
    Honda.horn();
    Honda.stop();

}
}
