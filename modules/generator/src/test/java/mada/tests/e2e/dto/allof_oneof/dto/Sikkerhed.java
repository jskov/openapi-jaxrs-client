/*
 * jboss-helloworld
 *
 * The version of the OpenAPI document: 1.0
 */

package mada.tests.e2e.dto.allof_oneof.dto;

import java.util.Objects;
import javax.json.bind.annotation.JsonbProperty;
import javax.validation.Valid;

/**
 * Sikkerhed
 */
@javax.annotation.processing.Generated(value = "dk.mada.jaxrs.Generator")
public class Sikkerhed extends Facilitet {
  public static final String JSON_PROPERTY_DIREKTE_PANT = "direktePant";
  @JsonbProperty(JSON_PROPERTY_DIREKTE_PANT)
  private SikkerhedDirektePant direktePant;

  public Sikkerhed direktePant(SikkerhedDirektePant direktePant) {
    this.direktePant = direktePant;
    return this;
  }

  /**
   * Get direktePant
   * @return direktePant
   **/
  @Valid
  public SikkerhedDirektePant getDirektePant() {
    return direktePant;
  }

  public void setDirektePant(SikkerhedDirektePant direktePant) {
    this.direktePant = direktePant;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (!(o instanceof Sikkerhed)) {
      return false;
    }
    Sikkerhed other = (Sikkerhed) o;
    return Objects.equals(this.direktePant, other.direktePant) &&
        super.equals(o);
  }

  @Override
  public int hashCode() {
    return Objects.hash(direktePant, super.hashCode());
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class Sikkerhed {");
    sb.append("\n    ").append(toIndentedString(super.toString()));
    sb.append("\n    direktePant: ").append(toIndentedString(direktePant));
    sb.append("\n}");
    return sb.toString();
  }

  private String toIndentedString(Object o) {
    return Objects.toString(o).replace("\n", "\n    ");
  }
}
