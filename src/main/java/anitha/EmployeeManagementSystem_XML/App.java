package anitha.EmployeeManagementSystem_XML;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        SessionFactory factory=new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
        Employee e1=new Employee();
        e1.setEid(2);
        e1.setEname("ABC");
        e1.setEsal(500000);
        Session session=factory.openSession();
        Transaction tx=session.beginTransaction();
        session.persist(e1);
        tx.commit();
        factory.close();
    }
}