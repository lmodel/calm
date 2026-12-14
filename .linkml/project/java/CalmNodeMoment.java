package example;

/* metamodel_version: 1.12.0 */
/* version: 1.4 */
import java.net.URI;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZonedDateTime;
import java.util.List;
import lombok.*;

/**
  A moment of a timeline: a node of type moment, with no interfaces, whose details point to the architecture of that moment. In a timeline that branches, it names the moment it follows.
**/
@Data
@EqualsAndHashCode(callSuper=false)
public class CalmNodeMoment extends CalmNode {

  private LocalDate validFrom;
  private List<String> adrs;
  private String predecessor;
  private String decisionStatus;
  private String decisionReason;


}