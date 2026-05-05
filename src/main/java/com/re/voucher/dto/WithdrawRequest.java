package com.re.voucher.dto;

import com.re.voucher.validation.MultipleOfTenThousand;
import jakarta.validation.constraints.NotNull;

public class WithdrawRequest {

    @NotNull(message = "Amount cannot be null")
    @MultipleOfTenThousand
    private Long withdrawAmount;

    public Long getWithdrawAmount() {
        return withdrawAmount;
    }

    public void setWithdrawAmount(Long withdrawAmount) {
        this.withdrawAmount = withdrawAmount;
    }
}