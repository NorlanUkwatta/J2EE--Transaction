package lk.jiat.jta.ejb;

import jakarta.annotation.Resource;
import jakarta.ejb.*;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.*;
import lk.jiat.jta.entity.User;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.math.BigDecimal;

@Stateless
@TransactionManagement(TransactionManagementType.CONTAINER)
//TransactionManagementType.BEAN means bean doing the transaction by itself
public class UserBeanImpl implements UserBean {

    @PersistenceContext(unitName = "JTA-PU")
    private EntityManager em;

    @EJB
    private AccountBean accountBean;

    //only can use with BEAN transaction management type.
//    @Resource
//    private UserTransaction tr;

    @Override
    public boolean login(String username, String password) {
        return false;
    }

    @TransactionAttribute(TransactionAttributeType.REQUIRED)
    @Override
    public boolean register(String name, String email, String password) {

        //If need to use hibernate session instead of JPA EntityManager
//        Session session = em.unwrap(Session.class);
//        Transaction transaction = session.beginTransaction();
//        session.persist(new User(name, email, password));
//
//        transaction.commit();

        em.persist(new User(name, email, password));

        return true;
    }

    //If transaction exist then it will use that transaction. Else it will create new transaction. Transaction Default is REQUIRED.
    //MANDATORY for get existing transaction.
    @TransactionAttribute(TransactionAttributeType.REQUIRED)
    @Override
    public void transfer(Long fromAccountNo, Long toAccountNo, BigDecimal amount) {
        //This is for logging purpose. purpose is to find is the same transaction object is being used or not. This also added in creadi and debit methods.
        //JTA + IIOP protocol used for this
        EntityTransaction entityTransaction = em.getTransaction();
        System.out.println("transfer:" + System.identityHashCode(entityTransaction));

        accountBean.credit(toAccountNo, amount);
        accountBean.debit(fromAccountNo, amount);
    }


}
