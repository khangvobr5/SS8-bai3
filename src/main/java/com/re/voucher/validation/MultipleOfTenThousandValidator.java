package com.re.voucher.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class MultipleOfTenThousandValidator
        implements ConstraintValidator<MultipleOfTenThousand, Long> {

    @Override
    public boolean isValid(Long value, ConstraintValidatorContext context) {

        // Best practice: không xử lý null ở đây
        if (value == null) {
            return true;
        }

        // Điều kiện 1: >= 50.000
        if (value < 50000) {
            return false;
        }

        // Điều kiện 2: bội số của 10.000
        return value % 10000 == 0;
    }
}