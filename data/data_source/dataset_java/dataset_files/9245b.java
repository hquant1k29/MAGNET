public class GPTCloneBench  {

 public void contextDestroyed (ServletContextEvent sce) {
	
        try  {
		
            Context initContext = new InitialContext();
			
            Context envContext = (Context) initContext.lookup("java:/comp/env");
			
            DataSource datasource = (DataSource) envContext.lookup("jdbc/database");
			
            Driver drv = new com.mysql.jdbc.Driver();
			
            DriverManager.deregisterDriver(drv);
			
        
		} catch (NamingException|SQLException ex)  {
		
            logger.error("Could not deregister driver:".concat(ex.getMessage()), ex);
			
        
		} finally  {
		
            datasource = null;
			
        
		}

	}


}