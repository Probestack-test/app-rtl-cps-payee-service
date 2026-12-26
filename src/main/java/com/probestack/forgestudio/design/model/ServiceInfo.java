package com.probestack.forgestudio.design.model;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * What this service is and who owns it.
 */
@Schema(name = "ServiceInfo", description = "What this service is and who owns it.")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-12-26T10:48:50.390282079Z[GMT]")public class ServiceInfo {

  private String name;

  private String owner;

  private String version;

  public ServiceInfo() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public ServiceInfo(String name, String owner, String version) {
    this.name = name;
    this.owner = owner;
    this.version = version;
  }

  public ServiceInfo name(String name) {
    this.name = name;
    return this;
  }

  /**
   * Name of the service.
   * @return name
  */
  @NotNull   @Schema(name = "name", example = "Payee Service", description = "Name of the service.", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("name")
  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public ServiceInfo owner(String owner) {
    this.owner = owner;
    return this;
  }

  /**
   * Team that owns the service.
   * @return owner
  */
  @NotNull   @Schema(name = "owner", example = "Digital Banking", description = "Team that owns the service.", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("owner")
  public String getOwner() {
    return owner;
  }

  public void setOwner(String owner) {
    this.owner = owner;
  }

  public ServiceInfo version(String version) {
    this.version = version;
    return this;
  }

  /**
   * Version that is running.
   * @return version
  */
  @NotNull   @Schema(name = "version", example = "1.0.0", description = "Version that is running.", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("version")
  public String getVersion() {
    return version;
  }

  public void setVersion(String version) {
    this.version = version;
  }
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ServiceInfo serviceInfo = (ServiceInfo) o;
    return Objects.equals(this.name, serviceInfo.name) &&
        Objects.equals(this.owner, serviceInfo.owner) &&
        Objects.equals(this.version, serviceInfo.version);
  }

  @Override
  public int hashCode() {
    return Objects.hash(name, owner, version);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ServiceInfo {\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    owner: ").append(toIndentedString(owner)).append("\n");
    sb.append("    version: ").append(toIndentedString(version)).append("\n");
    sb.append("}");
    return sb.toString();
  }

  /**
   * Convert the given object to string with each line indented by 4 spaces
   * (except the first line).
   */
  private String toIndentedString(Object o) {
    if (o == null) {
      return "null";
    }
    return o.toString().replace("\n", "\n    ");
  }
}

