package com.probestack.forgestudio.design.model;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * A saved payee.
 */
@Schema(name = "Payee", description = "A saved payee.")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-12-26T11:15:59.144991376Z[GMT]")public class Payee {

  private String payeeId;

  private String name;

  private String accountNumber;

  private String bankCode;

  /**
   * Tells if the account name was checked.
   */
  public enum StatusEnum {
    PENDING("PENDING"),
    
    VERIFIED("VERIFIED");

    private String value;

    StatusEnum(String value) {
      this.value = value;
    }

    @JsonValue
    public String getValue() {
      return value;
    }

    @Override
    public String toString() {
      return String.valueOf(value);
    }

    @JsonCreator
    public static StatusEnum fromValue(String value) {
      for (StatusEnum b : StatusEnum.values()) {
        if (b.value.equals(value)) {
          return b;
        }
      }
      throw new IllegalArgumentException("Unexpected value '" + value + "'");
    }
  }
  private StatusEnum status;

  public Payee() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public Payee(String payeeId, String name, String accountNumber, String bankCode, StatusEnum status) {
    this.payeeId = payeeId;
    this.name = name;
    this.accountNumber = accountNumber;
    this.bankCode = bankCode;
    this.status = status;
  }

  public Payee payeeId(String payeeId) {
    this.payeeId = payeeId;
    return this;
  }

  /**
   * Id of the payee.
   * @return payeeId
  */
  @NotNull   @Schema(name = "payeeId", example = "PYE-20417", description = "Id of the payee.", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("payeeId")
  public String getPayeeId() {
    return payeeId;
  }

  public void setPayeeId(String payeeId) {
    this.payeeId = payeeId;
  }

  public Payee name(String name) {
    this.name = name;
    return this;
  }

  /**
   * Name of the account holder.
   * @return name
  */
  @NotNull   @Schema(name = "name", example = "Asha Verma", description = "Name of the account holder.", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("name")
  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public Payee accountNumber(String accountNumber) {
    this.accountNumber = accountNumber;
    return this;
  }

  /**
   * Account number.
   * @return accountNumber
  */
  @NotNull   @Schema(name = "accountNumber", example = "004512887731", description = "Account number.", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("accountNumber")
  public String getAccountNumber() {
    return accountNumber;
  }

  public void setAccountNumber(String accountNumber) {
    this.accountNumber = accountNumber;
  }

  public Payee bankCode(String bankCode) {
    this.bankCode = bankCode;
    return this;
  }

  /**
   * Code of the bank branch.
   * @return bankCode
  */
  @NotNull   @Schema(name = "bankCode", example = "HDFC0001234", description = "Code of the bank branch.", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("bankCode")
  public String getBankCode() {
    return bankCode;
  }

  public void setBankCode(String bankCode) {
    this.bankCode = bankCode;
  }

  public Payee status(StatusEnum status) {
    this.status = status;
    return this;
  }

  /**
   * Tells if the account name was checked.
   * @return status
  */
  @NotNull   @Schema(name = "status", example = "VERIFIED", description = "Tells if the account name was checked.", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("status")
  public StatusEnum getStatus() {
    return status;
  }

  public void setStatus(StatusEnum status) {
    this.status = status;
  }
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    Payee payee = (Payee) o;
    return Objects.equals(this.payeeId, payee.payeeId) &&
        Objects.equals(this.name, payee.name) &&
        Objects.equals(this.accountNumber, payee.accountNumber) &&
        Objects.equals(this.bankCode, payee.bankCode) &&
        Objects.equals(this.status, payee.status);
  }

  @Override
  public int hashCode() {
    return Objects.hash(payeeId, name, accountNumber, bankCode, status);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class Payee {\n");
    sb.append("    payeeId: ").append(toIndentedString(payeeId)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    accountNumber: ").append(toIndentedString(accountNumber)).append("\n");
    sb.append("    bankCode: ").append(toIndentedString(bankCode)).append("\n");
    sb.append("    status: ").append(toIndentedString(status)).append("\n");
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

