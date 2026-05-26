package com.financetracker.finance_tracker.dto;

import com.financetracker.finance_tracker.model.Account.AccountType;
import jakarta.validation.constraints.*;
import lombok.Data;
import java.math.BigDecimal;

@Data
public class AccountDTO {

    @NotBlank(message = "Account name is required")
    private String name;

    @NotNull(message = "Account type is required")
    private AccountType type;

    private BigDecimal balance = BigDecimal.ZERO;

    private String currency = "CAD";

    private String description;
}