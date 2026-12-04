package com.interview.riskservice;

import java.util.concurrent.ThreadLocalRandom;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.context.request.async.DeferredResult;

@RestController
@RequestMapping("/api/risk-checks")
public class RiskCheckController {

    @PostMapping
    public DeferredResult<ResponseEntity<RiskCheckResponse>> check(@RequestBody RiskCheckRequest request) {
        DeferredResult<ResponseEntity<RiskCheckResponse>> result = new DeferredResult<>(-1L);
        ThreadLocalRandom random = ThreadLocalRandom.current();
        int outcome = random.nextInt(4);
        if (outcome < 2) {
            int score = random.nextInt(300, 851);
            result.setResult(ResponseEntity.ok(new RiskCheckResponse(request.getApplicationId(), score)));
        } else if (outcome == 2) {
            result.setResult(ResponseEntity.status(random.nextBoolean() ? 500 : 503).build());
        }
        return result;
    }
}
