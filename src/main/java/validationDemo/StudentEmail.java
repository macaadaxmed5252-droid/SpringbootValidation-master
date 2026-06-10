package validationDemo;


import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

//It tells Jakarta Bean Validation:
//This annotation is a validation rule, and this class contains the validation logic.
@Constraint(validatedBy = StudentEmailValidator.class)
@Target({ElementType.FIELD})
//This controls where you are allowed to use the annotation. You can use it on fields
@Retention(RetentionPolicy.RUNTIME)
//This controls how long the annotation exists.
//Spring/Jakarta Validation checks annotations while the application is running.

//This creates a custom annotation named StudentEmail
// This is not a normal interface. The @interface keyword means: I am defining an annotation.
public @interface StudentEmail {
    //looks like a method, but in annotations this means an annotation property.
    String message() default "Student email must end with .just.edu.so";

//This allows the annotation to work with validation groups.
//Without groups(), your custom annotation cannot properly participate in grouped validation.
    Class<?>[] groups() default {};

//This is required by Jakarta Bean Validation.
//Most of the time, you will not use it directly.
//It exists so validation frameworks can attach extra metadata to a constraint.
    Class<? extends Payload>[] payload() default {};
}
