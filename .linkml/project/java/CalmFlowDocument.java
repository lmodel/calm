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
  A flow in a document of its own, apart from its architecture
**/
@Data
@EqualsAndHashCode(callSuper=false)
public class CalmFlowDocument extends CalmFlow {

  private String flowDocumentSchema;
  private String flowDocumentId;
  private String architectureUrl;


}