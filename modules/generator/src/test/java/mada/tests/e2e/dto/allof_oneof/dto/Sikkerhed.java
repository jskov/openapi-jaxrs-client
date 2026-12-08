/*
 * jboss-helloworld
 *
 * The version of the OpenAPI document: 1.0
 */

package mada.tests.e2e.dto.allof_oneof.dto;

import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;
import javax.json.bind.annotation.JsonbProperty;
import javax.validation.Valid;

/**
 * Sikkerhed
 */
@javax.annotation.processing.Generated(value = "dk.mada.jaxrs.Generator")
public class Sikkerhed extends Facilitet {
  public static final String JSON_PROPERTY_AKTIVER = "aktiver";
  @JsonbProperty(JSON_PROPERTY_AKTIVER)
  private Set<SikkerhedAktiver> aktiver;

  public static final String JSON_PROPERTY_DIREKTE_PANT = "direktePant";
  @JsonbProperty(JSON_PROPERTY_DIREKTE_PANT)
  private SikkerhedDirektePant direktePant;

  public Sikkerhed aktiver(Set<SikkerhedAktiver> aktiver) {
    this.aktiver = aktiver;
    return this;
  }

  public Sikkerhed addAktiverItem(SikkerhedAktiver aktiverItem) {
    if (this.aktiver == null) {
      this.aktiver = new LinkedHashSet<>();
    }
    this.aktiver.add(aktiverItem);
    return this;
  }

  /**
   * Get aktiver
   * @return aktiver
   **/
  public Set<@Valid SikkerhedAktiver> getAktiver() {
    return aktiver;
  }

  public void setAktiver(Set<SikkerhedAktiver> aktiver) {
    this.aktiver = aktiver;
  }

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
    return Objects.equals(this.aktiver, other.aktiver) &&
        Objects.equals(this.direktePant, other.direktePant) &&
        super.equals(o);
  }

  @Override
  public int hashCode() {
    return Objects.hash(aktiver, direktePant, super.hashCode());
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class Sikkerhed {");
    sb.append("\n    ").append(toIndentedString(super.toString()));
    sb.append("\n    aktiver: ").append(toIndentedString(aktiver));
    sb.append("\n    direktePant: ").append(toIndentedString(direktePant));
    sb.append("\n}");
    return sb.toString();
  }

  private String toIndentedString(Object o) {
    return Objects.toString(o).replace("\n", "\n    ");
  }
}
