package lk.jiat.jta.ejb;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lk.jiat.jta.entity.User;
import org.hibernate.Session;
import org.hibernate.Transaction;

@Stateless
public class UserBeanImpl implements UserBean{

    @PersistenceContext(unitName = "JTA-PU")
    private EntityManager em;

    @Override
    public boolean login(String username, String password) {
        return false;
    }

    @Override
    public boolean register(String name, String email, String password) {

        //If need to use hibernate session instead of EntityManager
//        Session session = em.unwrap(Session.class);
//        Transaction transaction = session.beginTransaction();
//        session.persist(new User(name, email, password));
//
//        transaction.commit();


        em.persist(new User(name, email, password));

        return true;
    }
}
