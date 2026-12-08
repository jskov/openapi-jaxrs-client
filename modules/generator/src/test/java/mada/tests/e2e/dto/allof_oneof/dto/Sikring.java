/*
 * jboss-helloworld
 *
 * The version of the OpenAPI document: 1.0
 */

package mada.tests.e2e.dto.allof_oneof.dto;

import java.util.Objects;
import javax.json.bind.annotation.JsonbProperty;

/**
 * Sikring
 */
@javax.annotation.processing.Generated(value = "dk.mada.jaxrs.Generator")
public class Sikring {
  public static final String JSON_PROPERTY_REF_NR = "refNr";
  @JsonbProperty(JSON_PROPERTY_REF_NR)
  private Integer refNr;

  public Sikring refNr(Integer refNr) {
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
    if (!(o instanceof Sikring)) {
      return false;
    }
    Sikring other = (Sikring) o;
    return Objects.equals(this.refNr, other.refNr);
  }

  @Override
  public int hashCode() {
    return Objects.hash(refNr);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class Sikring {");
    sb.append("\n    refNr: ").append(toIndentedString(refNr));
    sb.append("\n}");
    return sb.toString();
  }

  private String toIndentedString(Object o) {
    return Objects.toString(o).replace("\n", "\n    ");
  }
}
