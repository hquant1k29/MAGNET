public class GPTCloneBench  {

public final void contextDestroyed (ServletContextEvent sce)  {
	
    ClassLoader cl = Thread.currentThread ().getContextClassLoader ();
		
    for (Enumeration<Driver> drivers = DriverManager.getDrivers();
		 drivers.hasMoreElements();
		)  {
		
        Driver driver = drivers.nextElement();
			
        if (driver.getClass ().getClassLoader () == cl)  {
			
            try  {
				 DriverManager.deregisterDriver(driver);
					 
				} 
            catch (SQLException e)  {
				 /* log here */ 
				}
        
			}
    
		}

	}


}