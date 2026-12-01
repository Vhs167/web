package lab3.utils;


import lab3.model.PointResult;
import java.math.BigDecimal;
import java.util.List;

public class ValidateUtil {

    private static final List<BigDecimal> ALLOWED_X = List.of(new BigDecimal("-4"), new BigDecimal("-3"),
            new BigDecimal("-2"), new BigDecimal("-1"), new BigDecimal("0"), new BigDecimal("1"),
            new BigDecimal("2"), new BigDecimal("3"), new BigDecimal("4"));

    private static final List<BigDecimal> ALLOWED_R = List.of(
            new BigDecimal("1"), new BigDecimal("2"), new BigDecimal("3"),
            new BigDecimal("4"), new BigDecimal("5"));


    public static String validateRequest(PointResult point) {
        if (point == null || point.getX() == null || point.getY() == null || point.getR() == null) {
            return "Нужны поля x, y, r";
        }

        String error = validateX(point.getX(), point.getSource());
        if (error != null) return error;

        error = validateY(point.getY());
        if (error != null) return error;


        return validateR(point.getR());
    }

    private static String validateX(BigDecimal x, String source) {
        if ("canvas".equals(source)){
            if( x.compareTo(new BigDecimal("-4")) < 0 || x.compareTo(new BigDecimal("4")) > 0){
                return "X должен быть от -4 до 4";
            }
        }
        else {
            if (!inSet(ALLOWED_X, x)) {
                 return "X должен входить в набор допустимых значений";
            }
        }
        return null;
    }

    private static String validateY(BigDecimal y){
        if (y.compareTo(new BigDecimal("-3")) <= 0 || y.compareTo(new BigDecimal("5")) >= 0) {
            return "Y должен быть больше -3 и меньше 5";

        }
        return null;
    }

    private static String validateR(BigDecimal r){
        if (!inSet(ALLOWED_R, r)) {
            return "R должен входить в набор допустимых значений";
        }
        return null;
    }

    private static boolean inSet(List<BigDecimal> list, BigDecimal value) {
        return list.stream().anyMatch(v -> v.compareTo(value) == 0);
    }
}
