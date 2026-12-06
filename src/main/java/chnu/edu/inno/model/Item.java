package chnu.edu.inno.model;


/*
  @author   george
  @project   inno
  @class  Item
  @version  1.0.0 
  @since 27/09/2026 - 18.59
*/

import chnu.edu.inno.enums.Times;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Item {
    @Id
    private String id;
    private String name;
    private Times times;
    private String code;
    private  int quantity;

    public Item(String name, Times times, String code, int quantity) {
        this.name = name;
        this.times = times;
        this.code = code;
        this.quantity = quantity;
    }

    public Item(String name, String code, int quantity) {
        this.name = name;
        this.code = code;
        this.quantity = quantity;
    }

    @Override
    public final boolean equals(Object o) {
        if (!(o instanceof Item item)) return false;

        return getId().equals(item.getId());
    }

    @Override
    public int hashCode() {
        return getId().hashCode();
    }
}
