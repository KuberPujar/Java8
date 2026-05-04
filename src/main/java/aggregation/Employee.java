package aggregation;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
@EqualsAndHashCode
@Getter
@Setter
public class Employee {
    private String name;
    private String department;
    private double salary;
    private String gender;
}
