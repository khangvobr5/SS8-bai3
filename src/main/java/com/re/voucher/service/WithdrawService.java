package com.re.voucher.service;

import org.springframework.stereotype.Service;

@Service
public class WithdrawService {

    public void withdraw(Long amount) {
        // giả lập xử lý nghiệp vụ
        System.out.println("Processing withdraw: " + amount);
    }
}