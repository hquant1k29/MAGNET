public class GPTCloneBench  {

public final void contextDestroyed (ServletContextEvent sce)  {
	
    ClassLoader cl = Thread.currentThread ().getContextClassLoader ();
		
    DriverManager.getDrivers().asIterator().removeIf(
        driver -> driver.getClass().getClassLoader() == cl);
		

	}


}