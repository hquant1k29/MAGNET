public class GPTCloneBench  {

 public void contextDestroyed (ServletContextEvent sce)  {
	
        DataSource datasource = null;
		
        try  {
		
            InitialContext initContext = new InitialContext ();
			
            Context envContext = (Context) initContext.lookup ("java:/comp/env");
			
            datasource = (DataSource) envContext.lookup ("jdbc/database");
			
            java.sql.Driver mySqlDriver = datasource.getConnection().getMetaData().getDriverName();
			
            DriverManager.deregisterDriver(mySqlDriver);
			
        
		}
        catch (NamingException|SQLException ex)  {
		
            logger.error("Could not deregister driver:".concat(ex.getMessage()), ex);
			
        
		} finally  {
		
            datasource = null;
			
        
		}

	}


}