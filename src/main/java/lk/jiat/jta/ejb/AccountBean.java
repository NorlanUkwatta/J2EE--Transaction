package lk.jiat.jta.ejb;

import java.math.BigDecimal;

public interface AccountBean {
    void credit(Long accountNo, BigDecimal amount);

    void debit(Long accountNo, BigDecimal amount);
}
