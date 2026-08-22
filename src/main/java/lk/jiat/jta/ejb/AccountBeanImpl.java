package lk.jiat.jta.ejb;

import jakarta.ejb.Stateless;
import jakarta.ejb.TransactionAttribute;
import jakarta.ejb.TransactionAttributeType;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import lk.jiat.jta.entity.Account;

import java.math.BigDecimal;

@Stateless
public class AccountBeanImpl implements AccountBean {

    @PersistenceContext(unitName = "JTA-PU")
    private EntityManager em;

    @TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
    @Override
    public void credit(Long accountNo, BigDecimal amount) {
        EntityTransaction entityTransaction = em.getTransaction();
        System.out.println("credit:"+System.identityHashCode(entityTransaction));
        try {
            //Example of JPQL (Java Persistence Query Language) - CREATE QUERY
//            Account account = em.createQuery("SELECT a FROM Account a WHERE a.accountNumber = :accountNumber", Account.class)
//                    .setParameter("accountNumber", accountNo)
//                    .getSingleResult();

            //Example of Named Query
            Account account = em.createNamedQuery("Account.findByAccountNo", Account.class)
                    .setParameter("accountNumber", accountNo)
                    .getSingleResult();

            account.setBalance(account.getBalance().add(amount));
            em.merge(account);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void debit(Long accountNo, BigDecimal amount) {
        EntityTransaction entityTransaction = em.getTransaction();
        System.out.println("debit:"+System.identityHashCode(entityTransaction));
        try {

            Account account = em.createNamedQuery("Account.findByAccountNo", Account.class)
                    .setParameter("accountNumber", accountNo)
                    .getSingleResult();

            account.setBalance(account.getBalance().subtract(amount));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
