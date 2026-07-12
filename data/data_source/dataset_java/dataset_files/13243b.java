public class GPTCloneBench  {

 public void contextDestroyed (ServletContextEvent sce)  {
	
         DataSource datasource;
		
        try  {
		
            Context initContext = new InitialContext ();
			
            Context envContext = (Context) initContext.lookup ("java:/comp/env");
			
            datasource = (DataSource) envContext.lookup ("jdbc/database");
			
            String driverName = datasource.getConnection().getMetaData().getDriverName();
			
            DriverManager.deregisterDriver(driverName);
			
        
		} catch (NamingException | SQLException ex)  {
		
            logger.error("Could not deregister driver:".concat(ex.getMessage()), ex);
			
        
		}finally  {
		
            datasource = null;
			
        
		}

	}


}