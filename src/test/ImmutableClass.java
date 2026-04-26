package test;

import java.math.BigDecimal;

public final class ImmutableClass {

    private BigDecimal b = BigDecimal.valueOf(0.3);
    private final StringBuilder v = new StringBuilder("");

    Number n = Double.valueOf(3);

    public BigDecimal getB() {
        return b;
    }
}
