/*
 * jboss-helloworld
 *
 * The version of the OpenAPI document: 1.0
 */

package mada.tests.e2e.dto.allof_oneof.dto;

import java.util.Objects;
import javax.json.bind.annotation.JsonbProperty;
import org.eclipse.microprofile.openapi.annotations.media.Schema;

/**
 * SikkerhedAktiver
 */
@javax.annotation.processing.Generated(value = "dk.mada.jaxrs.Generator")
public class SikkerhedAktiver {
  public static final String JSON_PROPERTY_ID = "id";
  @JsonbProperty(JSON_PROPERTY_ID)
  @Schema(nullable = true)
  private String id;

  public static final String JSON_PROPERTY_REF_NR = "refNr";
  @JsonbProperty(JSON_PROPERTY_REF_NR)
  @Schema(nullable = true)
  private Integer refNr;

  public SikkerhedAktiver id(String id) {
    this.id = id;
    return this;
  }

  /**
   * Get id
   * @return id
   **/
  public String getId() {
    return id;
  }

  public void setId(String id) {
    this.id = id;
  }

  public SikkerhedAktiver refNr(Integer refNr) {
    this.refNr = refNr;
    return this;
  }

  /**
   * Get refNr
   * @return refNr
   **/
  public Integer getRefNr() {
    return refNr;
  }

  public void setRefNr(Integer refNr) {
    this.refNr = refNr;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (!(o instanceof SikkerhedAktiver)) {
      return false;
    }
    SikkerhedAktiver other = (SikkerhedAktiver) o;
    return Objects.equals(this.id, other.id) &&
        Objects.equals(this.refNr, other.refNr);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, refNr);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SikkerhedAktiver {");
    sb.append("\n    id: ").append(toIndentedString(id));
    sb.append("\n    refNr: ").append(toIndentedString(refNr));
    sb.append("\n}");
    return sb.toString();
  }

  private String toIndentedString(Object o) {
    return Objects.toString(o).replace("\n", "\n    ");
  }
}
