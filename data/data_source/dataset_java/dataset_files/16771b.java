public class GPTCloneBench  {

public final void contextDestroyed (ServletContextEvent sce)  {
	
	Thread.currentThread().setContextClassLoader(null);
		
	DriverManager.drivers().forEachRemaining(driver ->  {
		
        try  {
			
            DriverManager.deregisterDriver(driver);
				
        
			} catch (SQLException e)  {
			
            e.printStackTrace();
				
        
			}
    
		});
		

	}


}