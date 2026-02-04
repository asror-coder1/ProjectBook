package asror_uz;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class Orders {

    private int id;
    private int bookid;
    private double totalprice;
    private String createddate;

}
