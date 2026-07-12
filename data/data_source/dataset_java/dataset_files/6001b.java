public class GPTCloneBench  {

public final void contextDestroyed (ServletContextEvent sce)  {
	
    ClassLoader cl = Thread.currentThread ().getContextClassLoader ();
		
    Enumeration < Driver > drivers = DriverManager.getDrivers ();
		
    while (drivers.hasMoreElements ())  {
		
        Driver driver = drivers.nextElement ();
			
        if (driver.getClass ().getClassLoader () == cl)  {
			
            try  {
				
                System.out.println ("Deregistering JDBC driver" + driver);
					
                DriverManager.deregisterDriver (driver);
					
            
				} catch (SQLException ex)  {
				
                System.err.println ("Error deregistering JDBC driver" + driver);
					
                ex.printStackTrace();
					
            
				}
        
			} else  {
			
            System.out.println ("Not deregistering JDBC driver" + driver + "as it does not belong to this webapp's ClassLoader");
				
        
			}
    
		}

	}


}