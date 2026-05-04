package aggregation;

import java.util.List;
import java.util.function.Consumer;
import java.util.stream.Collectors;

import static aggregation.DataUtils.getEmployees;

//Summing,Averaging,Counting
public class CollectorsTest {
    public static void main(String[] args) {
        Consumer<Double> consumer = System.out::println;
        List<Employee> employees = getEmployees();
        //Summing
        double totalSalary=employees.stream().collect(Collectors.summingDouble(Employee::getSalary));
        consumer.accept(totalSalary);
       double totalSalary_1= employees.stream().mapToDouble(Employee::getSalary).sum();
       consumer.accept(totalSalary_1);
    }
}
