package jm.task.core.jdbc.dao;
import jm.task.core.jdbc.model.User;
import jm.task.core.jdbc.util.Util;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import java.util.List;

public class UserDaoHibernateImpl implements UserDao {
    private final SessionFactory sessionFactory = Util.getConnection();

    public UserDaoHibernateImpl() {

    }

    @Override
    public void createUsersTable() {
        String sql = """
                        CREATE TABLE IF NOT Exists user
                                (Id INT AUTO_INCREMENT PRIMARY KEY,
                                 name VARCHAR(20),
                                LastName VARCHAR(20),
                                Age TINYINT
                );""";
        try(Session session = sessionFactory.getCurrentSession()) {

            session.beginTransaction(); // открываем транзакцию
            session.createSQLQuery(sql).executeUpdate(); // сохраняем объект в БД
            session.getTransaction().commit(); // закрываем транзакцию
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void dropUsersTable() {
        String sql = "DROP TABLE IF EXISTS user";

        try (Session session = sessionFactory.getCurrentSession()) {
            session.beginTransaction();
            session.createSQLQuery(sql).executeUpdate(); // сохраняем объект в БД
            session.getTransaction().commit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void saveUser(String name, String lastName, byte age) {

        try (Session session = sessionFactory.getCurrentSession()) {
            User user = new User(name, lastName, age);

            session.beginTransaction(); // открываем транзакцию
            session.save(user); // сохраняем объект в БД
            session.getTransaction().commit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void removeUserById(long id) {

        try (Session session = sessionFactory.getCurrentSession()) {

            session.beginTransaction();
            User user = session.get(User.class, id);
            session.delete(user);
            session.getTransaction().commit();
            System.out.println("Done");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<User> getAllUsers() {
        return sessionFactory.openSession().createQuery("from User").list();
    }


    @Override
    public void cleanUsersTable() {
        try (Session session = sessionFactory.openSession()) {

           session.beginTransaction();
            session.createQuery("delete from User").executeUpdate();
            session.getTransaction().commit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}