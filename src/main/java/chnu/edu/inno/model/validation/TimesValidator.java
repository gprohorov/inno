package chnu.edu.inno.model.validation;


/*
  @author   george
  @project   inno
  @class  TimesValidator
  @version  1.0.0 
  @since 01/10/2026 - 22.16
*/

import chnu.edu.inno.model.annotation.TimesValid;
import chnu.edu.inno.model.dto.request.ItemCreateRequest;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
public class TimesValidator  implements ConstraintValidator<TimesValid, ItemCreateRequest> {
 private static final String[] ALLOWED_TIMES = {"FIRST", "SECOND", "THIRD"};
    @Override
    public boolean isValid(ItemCreateRequest value, ConstraintValidatorContext context) {
        return ALLOWED_TIMES != null && ALLOWED_TIMES.length > 0
                && Arrays.asList(ALLOWED_TIMES).contains(value.getTimes());
    }
}
