public class GPTCloneBench  {

  public void contextDestroyed (ServletContextEvent sce)  {
	
        try  {
		
            DataSource datasource;
			
            Context initContext = new InitialContext();
			
            Context envContext = (Context) initContext.lookup("java:/comp/env");
			
            datasource = (DataSource) envContext.lookup("jdbc/database");
			
            String url = datasource.getConnection().getMetaData().getURL();
			
            DriverManager.deregisterDriver("jdbc:mysql://localhost:3306/");
			
        
		} catch (NamingException ex)  {
		
            logger.error("NamingException while deregistering driver:".concat(ex.getMessage()), ex);
			
        
		} catch (SQLException ex)  {
		
            logger.error("SQL Exception while deregistering driver:".concat(ex.getMessage()), ex);
			
        
		} finally  {
		
            datasource = null;
			
        
		}

	}


}