package com.re.voucher.controller;

import com.re.voucher.dto.WithdrawRequest;
import com.re.voucher.service.WithdrawService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/wallet")
public class WithdrawController {

    private final WithdrawService withdrawService;

    public WithdrawController(WithdrawService withdrawService) {
        this.withdrawService = withdrawService;
    }

    @PostMapping("/withdraw")
    public ResponseEntity<?> withdraw(@Valid @RequestBody WithdrawRequest request) {

        withdrawService.withdraw(request.getWithdrawAmount());

        return ResponseEntity.ok("Withdraw successful");
    }
}