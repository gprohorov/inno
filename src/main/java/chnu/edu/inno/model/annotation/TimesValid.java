package chnu.edu.inno.model.annotation;


/*
  @author   george
  @project   inno
  @class  TimesValid
  @version  1.0.0 
  @since 01/10/2026 - 22.11
*/

import chnu.edu.inno.model.validation.TimesValidator;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = TimesValidator.class)
@Documented
public @interface TimesValid {
    String message() default "Allowed values are FIRST, SECOND, THIRD";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
