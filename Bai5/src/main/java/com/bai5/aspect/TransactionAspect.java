package com.bai5.aspect;

import com.bai5.dto.TransactionRequest;
import com.bai5.exception.HighRiskException;
import com.bai5.exception.InvalidAddressException;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class TransactionAspect {
    @Around("execution(* com.bai5.service.TransactionService.performTransaction(..))")
    public Object validateAndLog(ProceedingJoinPoint joinPoint) throws Throwable {
        Object[] args = joinPoint.getArgs();

        TransactionRequest request = (TransactionRequest) args[0];

        System.out.println("LOG: Nhận giao dịch " + request.getAmount());

        if (request.getAmount() < 0) {
            throw new IllegalArgumentException("Số tiền không được âm");
        }

        if (request.getWalletAddress() == null || request.getWalletAddress().length() < 5) {
            throw new InvalidAddressException("Địa chỉ ví không hợp lệ");
        }

        if (request.getAmount() > 10000) {
            throw new HighRiskException("Giao dịch > 10,000 USD cần duyệt thủ công");
        }

        Object result = joinPoint.proceed();

        System.out.println("LOG: Giao dịch thành công");

        return result;
    }
}
