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
 * SikkerhedDirektePant
 */
@javax.annotation.processing.Generated(value = "dk.mada.jaxrs.Generator")
public class SikkerhedDirektePant {
  public static final String JSON_PROPERTY_REG_NR = "regNr";
  @JsonbProperty(JSON_PROPERTY_REG_NR)
  @Schema(nullable = true)
  private Integer regNr;

  public SikkerhedDirektePant regNr(Integer regNr) {
    this.regNr = regNr;
    return this;
  }

  /**
   * Get regNr
   * @return regNr
   **/
  public Integer getRegNr() {
    return regNr;
  }

  public void setRegNr(Integer regNr) {
    this.regNr = regNr;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (!(o instanceof SikkerhedDirektePant)) {
      return false;
    }
    SikkerhedDirektePant other = (SikkerhedDirektePant) o;
    return Objects.equals(this.regNr, other.regNr);
  }

  @Override
  public int hashCode() {
    return Objects.hash(regNr);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SikkerhedDirektePant {");
    sb.append("\n    regNr: ").append(toIndentedString(regNr));
    sb.append("\n}");
    return sb.toString();
  }

  private String toIndentedString(Object o) {
    return Objects.toString(o).replace("\n", "\n    ");
  }
}
