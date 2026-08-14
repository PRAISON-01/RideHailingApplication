package ng.ridehailingapp.data.models;

import lombok.Data;
import org.springframework.data.annotation.Id;

import java.lang.annotation.Documented;
import java.math.BigDecimal;
@Data
public class Ride {
    @Id
    private String id;
    private String Destination;
    private String from;
    private BigDecimal amountPaid;
    private Session sessionStatus;
    private Driver driver;
    private Passenger passenger;
}
