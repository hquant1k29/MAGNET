public class GPTCloneBench  {

public final void contextDestroyed (ServletContextEvent sce)  {
	
    ClassLoader cl = Thread.currentThread ().getContextClassLoader ();
		
    DriverManager.drivers ().forEachRemaining(driver ->  {
		
        if (driver.getClass().getClassLoader() == cl)  {
			
            try  {
				
                DriverManager.deregisterDriver(driver);
					
            
				} catch (SQLException e)  {
				
                e.printStackTrace();
					
            
				}
        
			}
    
		});
		

	}


}