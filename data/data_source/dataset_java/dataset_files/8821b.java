public class GPTCloneBench  {

public final void contextDestroyed (ServletContextEvent sce)  {
	
    ClassLoader cl = this.getClass().getClassLoader();
		
    Enumeration<Driver> drivers = DriverManager.getDrivers();
		
    while(drivers.hasMoreElements())  {
		
        Driver driver = drivers.nextElement();
			
        if (driver.getClass().getClassLoader() == cl)  {
			
            try  {
				 DriverManager.deregisterDriver(driver);
					 
				} 
            catch (SQLException ex)  {
				 //log exception 
            
				}
        
			} 
    
		}

	}


}