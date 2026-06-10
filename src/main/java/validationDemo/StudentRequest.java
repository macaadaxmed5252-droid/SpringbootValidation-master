package validationDemo;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;



@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class StudentRequest {

@Null(
        groups = ValidationGroups.Create.class,
        message = "ID must not be provided when creating a student"
)
@NotNull(
        groups =ValidationGroups.Update.class,
        message = "ID is required when updating a student"
)
private Long id;

@NotBlank(
        groups = {
                ValidationGroups.Create.class,
                ValidationGroups.Update.class
        },
        message = "Name is required"
)
private String name;

@NotBlank(
        groups = {
                ValidationGroups.Create.class,
                ValidationGroups.Update.class
        },
        message = "Email is required"
)
@Email(
        groups = {
                ValidationGroups.Create.class,
                ValidationGroups.Update.class
        },
        message = "Email must be valid"
)
@StudentEmail(
        groups = {
                ValidationGroups.Create.class,
                ValidationGroups.Update.class
        },
        message = "Student email must be an education email and ends with .just.edu.so"
)
private String email;

@Valid
@NotNull(
        groups = {
                ValidationGroups.Create.class,
                ValidationGroups.Update.class
        },
        message = "Address is required"
)
private AddressREquest address;

        @NotEmpty(
                groups = {
                        ValidationGroups.Create.class,
                        ValidationGroups.Update.class
                },
                message = "At least one course is required"
        )
private List< @NotBlank(
                groups = {
                        ValidationGroups.Create.class,
                        ValidationGroups.Update.class
                },
                message = "Course name cannot be blank"
        ) String> courses;
}
