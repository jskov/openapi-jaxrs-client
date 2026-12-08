/*
 * jboss-helloworld
 *
 * The version of the OpenAPI document: 1.0
 */

package mada.tests.e2e.dto.allof_oneof.dto;

import java.util.Objects;
import javax.json.bind.annotation.JsonbProperty;

/**
 * SikkerhedKeys
 */
@javax.annotation.processing.Generated(value = "dk.mada.jaxrs.Generator")
public class SikkerhedKeys {
  public static final String JSON_PROPERTY_REG_NR = "regNr";
  @JsonbProperty(JSON_PROPERTY_REG_NR)
  private Integer regNr;

  public SikkerhedKeys regNr(Integer regNr) {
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
    if (!(o instanceof SikkerhedKeys)) {
      return false;
    }
    SikkerhedKeys other = (SikkerhedKeys) o;
    return Objects.equals(this.regNr, other.regNr);
  }

  @Override
  public int hashCode() {
    return Objects.hash(regNr);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SikkerhedKeys {");
    sb.append("\n    regNr: ").append(toIndentedString(regNr));
    sb.append("\n}");
    return sb.toString();
  }

  private String toIndentedString(Object o) {
    return Objects.toString(o).replace("\n", "\n    ");
  }
}
