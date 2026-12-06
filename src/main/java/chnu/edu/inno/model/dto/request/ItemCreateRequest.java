package chnu.edu.inno.model.dto.request;


/*
  @author   george
  @project   inno
  @class  ItemCreateRequest
  @version  1.0.0 
  @since 01/10/2026 - 21.23
*/

import chnu.edu.inno.enums.Times;
import chnu.edu.inno.model.annotation.TimesValid;
import lombok.Data;

@Data
@TimesValid
public class ItemCreateRequest {
    private String name;

    private Times times;
    private String code;
    private  int quantity;

}
