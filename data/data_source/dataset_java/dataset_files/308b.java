public class GPTCloneBench  {

public void contextDestroyed (ServletContextEvent sce)  {
	
    Context initContext = new InitialContext ();
		
    Context envContext = (Context) initContext.lookup ("java:/comp/env");
		
    DataSource datasource = (DataSource) envContext.lookup ("jdbc/database");
		
    try  {
		
        java.sql.Driver oracleDriver = DriverManager.getDriver ("jdbc:oracle:thin:@localhost:1521:");
			
        DriverManager.deregisterDriver (oracleDriver);
			
    
		} catch (SQLException ex)  {
		
        logger.info ("Could not deregister driver:".concat (ex.getMessage ()));
			
    
		}
    dataSource = null;
		

	}


}