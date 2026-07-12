public class GPTCloneBench  {

public final void contextDestroyed( ServletContextEvent sce )  {
	
    ClassLoader cl = Thread.currentThread().getContextClassLoader();
		
    Enumeration <Driver> drivers = DriverManager.getDrivers();
		
    
    while( drivers.hasMoreElements() )  {
		
        Driver driver = drivers.nextElement();
			
        if( driver.getClass().getClassLoader() == cl )  {
			
            try  {
				
                log.info("Deregistering JDBC driver " + driver);
					
                DriverManager.deregisterDriver( driver );
					
            
				}
            catch( SQLException e )  {
				
                log.error("Error deregistering JDBC driver " + driver, e);
					
            
				}
        
			}
        else  {
			
            log.trace("Not deregistering JDBC driver " + driver + " as it doesn't belong to this webapp's classloader");
				
        
			}
    
		}

	}


}