package com.interview.riskservice;

import java.math.BigDecimal;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/rates")
public class RateController {

    @GetMapping("/{months}")
    public RateResponse rate(@PathVariable int months) {
        if (months < 1 || months > 72) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST);
        }
        BigDecimal rate = months <= 12 ? new BigDecimal("9.50")
                : months <= 36 ? new BigDecimal("11.25") : new BigDecimal("13.75");
        return new RateResponse(months, rate);
    }
}
