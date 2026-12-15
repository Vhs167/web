package lab4.service;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class AreaCheckService {
    private static final BigDecimal ZERO = BigDecimal.ZERO;
    private static final BigDecimal TWO = BigDecimal.valueOf(2);

    public boolean checkHit(BigDecimal x, BigDecimal y, BigDecimal r) {

        BigDecimal halfR = r.divide(TWO);

        if (x.compareTo(ZERO) >= 0 && y.compareTo(ZERO) > 0) {
            return x.compareTo(halfR) <= 0 && y.compareTo(r) <= 0;
        }

        if (x.compareTo(ZERO) <= 0 && y.compareTo(ZERO) >= 0) {
            return y.compareTo(x.divide(TWO).add(halfR)) <= 0;
        }

        if (x.compareTo(ZERO) >= 0 && y.compareTo(ZERO) <= 0) {
            return x.multiply(x).add(y.multiply(y)).compareTo(r.multiply(r)) <= 0;
        }


        return false;
    }
}

