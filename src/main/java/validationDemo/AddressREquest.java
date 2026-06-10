package validationDemo;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
@NoArgsConstructor
public class AddressREquest {
    @NotBlank(  groups = {
            ValidationGroups.Create.class,
            ValidationGroups.Update.class
    }, message = "Street is required")
    private String street;
    @NotBlank( groups = {
            ValidationGroups.Create.class,
            ValidationGroups.Update.class
    },
            message = "City is required")
    private String city;
}
