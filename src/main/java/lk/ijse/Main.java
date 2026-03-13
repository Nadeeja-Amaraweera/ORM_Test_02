package lk.ijse;

import lk.ijse.config.FactoryConfiguration;
import lk.ijse.entity.Order;
import lk.ijse.entity.Person;
import lk.ijse.entity.User;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        User user = User.builder().address("Galle").email("nadeejaamaraweera@gmail.com").build();

        Person person = new Person();
        person.setName("Nadeeja");

        Order order1 = new Order();
        order1.setOrderDate(String.valueOf(LocalDate.now()));
        order1.setPerson(person);

        Order order2 = new Order();
        order2.setOrderDate(String.valueOf(LocalDate.now()));
        order2.setPerson(person);

        List<Order> orders = new ArrayList<>();
        orders.add(order1);
        orders.add(order2);

        person.setOrders(orders);

        Session session = FactoryConfiguration.getInstance().getSession();
        Transaction transaction = session.beginTransaction();
        session.persist(person);
        transaction.commit();
        session.close();
    }
}