package ng.ridehailingapp.data.models;

import lombok.Data;
import org.springframework.data.annotation.Id;

@Data
public class Passenger {
    @Id
    private String id;
    private String name;
    private String email;
    private String password;
}
