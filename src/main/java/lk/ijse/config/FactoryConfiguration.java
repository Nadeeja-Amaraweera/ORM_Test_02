package lk.ijse.config;

import lk.ijse.entity.NIC;
import lk.ijse.entity.Order;
import lk.ijse.entity.Person;
import lk.ijse.entity.User;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class FactoryConfiguration {
    private static FactoryConfiguration factoryConfiguration;

//    Thread self - thread dekema use karata awlak wen na
    private SessionFactory sessionFactory;

    //can not new factoryconfiguration() - outside from class
    private FactoryConfiguration() {
        Configuration configuration = new Configuration();
        configuration.configure("hibernate.cfg.xml");

//        configuration.addAnnotatedClass(User.class); //add here to all ur entity classes
//        configuration.addAnnotatedClass(NIC.class);

        configuration.addAnnotatedClass(Person.class);
        configuration.addAnnotatedClass(Order.class);

        sessionFactory = configuration.buildSessionFactory();

    }

    public static FactoryConfiguration getInstance() {
        return factoryConfiguration == null ?
                factoryConfiguration = new FactoryConfiguration():
                factoryConfiguration;
    }

    public Session getSession() {
        Session session = sessionFactory.openSession();
        return session;
    }
}
