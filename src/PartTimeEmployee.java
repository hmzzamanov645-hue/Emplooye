import java.util.Scanner;

public class PartTimeEmployee extends Employee {
    public double hourSalary;
    public double monthSalary;
    public double daySalary;
    public int dayHour;


    @Override
    public void calculateSalary() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("saatliq maas input");
        this.hourSalary = scanner.nextDouble();
        System.out.println("gunluk saat input");
        this.dayHour = scanner.nextInt();
        this.daySalary = hourSalary * dayHour;
        System.out.println("ayliq maas cap");
        this.monthSalary = daySalary * 30;
        System.out.println(this.monthSalary);
    }


}



