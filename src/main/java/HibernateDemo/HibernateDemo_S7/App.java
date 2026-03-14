package HibernateDemo.HibernateDemo_S7;

import org.hibernate.Session;

import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.boot.Metadata;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.query.Query;

import java.util.List;
public class App {
    public static void main(String[] args) {
        
    	StandardServiceRegistry ssr = new StandardServiceRegistryBuilder().configure("hibernate.cfg.xml").build();
    	Metadata md = new MetadataSources(ssr).getMetadataBuilder().build();
    	SessionFactory sf = md.getSessionFactoryBuilder().build(); 
    	Session s = sf.openSession(); 
    	Transaction t;  // transaction is used for rollback and commit

    	Query q =s.createQuery("FROM Employee e order by e.fname desc");
    	List<Employee> emp = q.list();//emp contains list of employee records
    	for(Employee i:emp)
    	{
    		System.out.println(i.regno+"   "+i.getFname()+"   "+i.getLname());
    	}
    	 t=s.beginTransaction();
          t.commit();	 
    }
}