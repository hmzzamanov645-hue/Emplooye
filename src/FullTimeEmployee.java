import java.util.Scanner;

public class FullTimeEmployee extends Employee {
    public double salary;

    @Override
    public void calculateSalary() {
        Scanner scanner=new Scanner(System.in);
        System.out.println("input maas");
        this.salary=scanner.nextDouble();
        System.out.println("worker salary= "+ salary);


    }
}
