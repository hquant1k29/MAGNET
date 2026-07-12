public class GPTCloneBench  {

public void contextDestroyed (ServletContextEvent sce)  {
	
    InitialContext initContext = new InitialContext();
		
    Context envContext = (Context) initContext.lookup("java:/comp/env");
		
    DataSource datasource = (DataSource) envContext.lookup("jdbc/database");
		
    try  {
		
        java.sql.Driver mySqlDriver = DriverManager.getDriver("jdbc:mysql://localhost:3306/");
			
        DriverManager.deregisterDriver(mySqlDriver);
			
    
		} catch (SQLException e)  {
		
        logger.info("Could not deregister driver:".concat(e.getMessage()));
			
    
		}
    dataSource = null;
		

	}


}