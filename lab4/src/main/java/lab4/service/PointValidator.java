package lab4.service;

import org.springframework.stereotype.Service;


import java.math.BigDecimal;
import java.util.List;
import java.util.regex.Pattern;

@Service
public class PointValidator {

    private static final List<BigDecimal> ALLOWED_X = List.of(new BigDecimal("-5"),
            new BigDecimal("-4"), new BigDecimal("-3"), new BigDecimal("-2"),
            new BigDecimal("-1"), new BigDecimal("0"), new BigDecimal("1"),
            new BigDecimal("2"), new BigDecimal("3"));

    private static final List<BigDecimal> ALLOWED_R = List.of(new BigDecimal("1"),
            new BigDecimal("1.5"), new BigDecimal("2"),
            new BigDecimal("2.5"), new BigDecimal("3"));

    private static final Pattern NUMBER = Pattern.compile("-?\\d+(\\.\\d+)?");


    public BigDecimal parseX(String xStr) {


        BigDecimal x = parseNumber(xStr, "X");

        if (x.compareTo(new BigDecimal("-5")) < 0 || x.compareTo(new BigDecimal("3")) > 0) {
            throw new InvalidPointException("X должен принимать значение от -5 до 3");
        }

        return x;
    }

    public BigDecimal parseY(String yStr) {


        BigDecimal y = parseNumber(yStr, "Y");

        if(y.compareTo(new BigDecimal("-5")) < 0 || y.compareTo(new BigDecimal("5")) > 0) {
            throw new InvalidPointException("Y не входит в допустимый интервал");
        }

        return y;
    }

    public BigDecimal parseR(String rStr) {


        BigDecimal r = parseNumber(rStr, "R");

        if(!inSet(ALLOWED_R, r)) {
            throw new InvalidPointException("R не входит в набор допустимых значений!");
        }

        return r;
    }

    public List<BigDecimal> getAllowedX() {
        return ALLOWED_X;
    }

    public List<BigDecimal> getAllowedR() {
        return ALLOWED_R;
    }

    public boolean inSet(List<BigDecimal> list, BigDecimal value) {
        return list.stream().anyMatch(v -> v.compareTo(value) == 0);
    }

    private BigDecimal parseNumber(String numberStr, String fieldName) {
        if (numberStr == null || numberStr.isBlank()) {
            throw new InvalidPointException("Введите значение " + fieldName);
        }

        numberStr = numberStr.replace("," , ".").trim();

        if(!NUMBER.matcher(numberStr).matches()) {
            throw new InvalidPointException("Некорректное значение " + fieldName);
        }

        return new BigDecimal(numberStr);
    }

}
