public class GPTCloneBench  {

public final void contextDestroyed (ServletContextEvent sce)  {
	
    ClassLoader cl = Thread.currentThread ().getContextClassLoader ();
		
    DriverManager.drivers ()
            .forEachRemaining(driver ->  {
		
                try  {
			 
                    if (driver.getClass().getClassLoader() == cl) {
				  
                        DriverManager.deregisterDriver(driver);
					 
                    
				}
                
			} catch (SQLException e)  {
			 /* log exception */ 
			}
            
		}
    );
		

	}


}