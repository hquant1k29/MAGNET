public class GPTCloneBench  {

 public void contextDestroyed (ServletContextEvent sce)  {
	
        try  {
		
            Context initContext = new InitialContext ();
			
            Context envContext = (Context) initContext.lookup ("java:/comp/env");
			
            DataSource datasource = (DataSource) envContext.lookup ("jdbc/database");
			
            Driver driver = new com.mysql.jdbc.Driver();
			
            DriverManager.deregisterDriver(driver);
			
        
		} catch (NamingException ex)  {
		
            logger.error("NamingException while deregistering driver:".concat(ex.getMessage()), ex);
			
        
		} catch (SQLException ex)  {
		
            logger.error("SQL Exception while deregistering driver:".concat(ex.getMessage()), ex);
			
        
		} finally  {
		
            datasource = null;
			
        
		}

	}


}