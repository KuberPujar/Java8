package aggregation;

import lombok.experimental.UtilityClass;

import java.util.Arrays;
import java.util.List;

@UtilityClass
public class DataUtils {
    public static List<Employee> getEmployees() {
   return Arrays.asList(
                Employee.builder().name("Alice").department("Engineering").salary(85000).gender("Female").build(),
                Employee.builder().name("Bob").department("Engineering").salary(90000).gender("Male").build(),
                Employee.builder().name("Charlie").department("HR").salary(60000).gender("Male").build(),
                Employee.builder().name("Diana").department("HR").salary(72000).gender("Female").build(),
                Employee.builder().name("Eve").department("Sales").salary(55000).gender("Female").build()
        );
    }
}
