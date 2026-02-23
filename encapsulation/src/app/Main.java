package app;

public class Main {
    public static void main(String[] args) {

        Employee employee = new Employee(
                "John Smith",
                "Developer",
                "john.smith@gmail.com",
                "+491234567890",
                25
        );

        System.out.println(employee);

        Car car = new Car();
        car.start();


    }
}
