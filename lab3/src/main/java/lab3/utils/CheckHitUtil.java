package lab3.utils;

import java.math.BigDecimal;

public class CheckHitUtil {
    public static boolean checkHit(BigDecimal x, BigDecimal y, BigDecimal r) {
        BigDecimal zero = new BigDecimal("0");
        BigDecimal two = new BigDecimal("2");
        BigDecimal minusTwo = new BigDecimal("-2");

        BigDecimal halfR = r.divide(two);

        if (x.compareTo(zero) >= 0 && y.compareTo(zero) > 0) {
            return x.compareTo(halfR) <= 0 && y.compareTo(r) <= 0 && y.compareTo(x.multiply(minusTwo).add(r)) <= 0;
        }

        if (x.compareTo(zero) <= 0 && y.compareTo(zero) >= 0) {
            return x.compareTo(halfR.negate()) >= 0 && y.compareTo(r) <= 0;
        }

        if (x.compareTo(zero) <= 0 && y.compareTo(zero) <= 0) {
            return x.multiply(x).add(y.multiply(y)).compareTo(r.multiply(r)) <= 0;
        }

        return false;
    }
}
