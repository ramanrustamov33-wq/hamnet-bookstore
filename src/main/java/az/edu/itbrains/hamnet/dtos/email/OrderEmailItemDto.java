package az.edu.itbrains.hamnet.dtos.email;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class OrderEmailItemDto {
    private String name;
    private int quantity;
    private String photoUrl;
}
