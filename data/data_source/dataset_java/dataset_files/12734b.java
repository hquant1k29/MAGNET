public class GPTCloneBench  {

public final void contextDestroyed (ServletContextEvent sce)  {
	
    ClassLoader cl = Thread.currentThread ().getContextClassLoader ();
		
    for (Driver driver : Collections.list(DriverManager.getDrivers()))  {
		
        if (driver.getClass ().getClassLoader () == cl)  {
			
            DriverManager.deregisterDriver (driver);
				
        
			}
    
		}

	}


}