package com.probestack.forgestudio.design.model;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * The payee to save.
 */
@Schema(name = "PayeeRequest", description = "The payee to save.")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-12-26T11:15:59.144991376Z[GMT]")public class PayeeRequest {

  private String name;

  private String accountNumber;

  private String bankCode;

  public PayeeRequest() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public PayeeRequest(String name, String accountNumber, String bankCode) {
    this.name = name;
    this.accountNumber = accountNumber;
    this.bankCode = bankCode;
  }

  public PayeeRequest name(String name) {
    this.name = name;
    return this;
  }

  /**
   * Name of the account holder.
   * @return name
  */
  @NotNull @Size(min = 2, max = 80)   @Schema(name = "name", example = "Asha Verma", description = "Name of the account holder.", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("name")
  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public PayeeRequest accountNumber(String accountNumber) {
    this.accountNumber = accountNumber;
    return this;
  }

  /**
   * Account number.
   * @return accountNumber
  */
  @NotNull @Pattern(regexp = "^[0-9]{9,18}$")   @Schema(name = "accountNumber", example = "004512887731", description = "Account number.", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("accountNumber")
  public String getAccountNumber() {
    return accountNumber;
  }

  public void setAccountNumber(String accountNumber) {
    this.accountNumber = accountNumber;
  }

  public PayeeRequest bankCode(String bankCode) {
    this.bankCode = bankCode;
    return this;
  }

  /**
   * Code of the bank branch.
   * @return bankCode
  */
  @NotNull @Size(min = 11, max = 11)   @Schema(name = "bankCode", example = "HDFC0001234", description = "Code of the bank branch.", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("bankCode")
  public String getBankCode() {
    return bankCode;
  }

  public void setBankCode(String bankCode) {
    this.bankCode = bankCode;
  }
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    PayeeRequest payeeRequest = (PayeeRequest) o;
    return Objects.equals(this.name, payeeRequest.name) &&
        Objects.equals(this.accountNumber, payeeRequest.accountNumber) &&
        Objects.equals(this.bankCode, payeeRequest.bankCode);
  }

  @Override
  public int hashCode() {
    return Objects.hash(name, accountNumber, bankCode);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class PayeeRequest {\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    accountNumber: ").append(toIndentedString(accountNumber)).append("\n");
    sb.append("    bankCode: ").append(toIndentedString(bankCode)).append("\n");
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

