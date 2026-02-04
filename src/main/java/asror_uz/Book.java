package asror_uz;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class Book {

    private long id;
    private String name;
    private String title;
    private String author;
    private Double price;
    private long categoryid;
    private long count;


}
