public class GPTCloneBench  {

public final void contextDestroyed (ServletContextEvent sce)  {
	
    ClassLoader cl = Thread.currentThread ().getContextClassLoader ();
		
    DriverManager.drivers ().asIterator().removeIf(
            driver -> driver.getClass ().getClassLoader () == cl
    );
		

	}


}