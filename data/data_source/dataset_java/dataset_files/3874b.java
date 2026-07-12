public class GPTCloneBench  {

public final void contextDestroyed( ServletContextEvent sce )  {
	
    ClassLoader cl = Thread.currentThread().getContextClassLoader();
		
    Enumeration <Driver> drivers = DriverManager.getDrivers();
		
    while( drivers.hasMoreElements() )  {
		
        Driver driver = drivers.nextElement();
			
        if( driver.getClass().getClassLoader() == cl )  {
			
            try  {
				
                System.out.println("De-registering JDBC driver " + driver );
					
                DriverManager.deregisterDriver( driver );
					
            
				}
            catch( SQLException ex )  {
				
                System.out.println("Error deregistering JDBC driver " + driver + ex);
					
            
				}
        
			}
        else  {
			
            System.out.println("Not deregistering JDBC driver " + driver + " as it doesn't belong to this webapp's classloader");
				
        
			}
    
		}

	}


}