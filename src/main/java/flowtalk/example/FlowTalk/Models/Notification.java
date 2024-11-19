package flowtalk.example.FlowTalk.Models;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;
import java.time.LocalTime;

@Getter
@Setter
@NoArgsConstructor
@Document(collection = "notification")
public class Notification {
    @Id
    private String notificationId;
    private String notificationContent;
    private LocalTime notificationTime;
    private LocalDate notificationDate;
}
// temporary unused model (future model)