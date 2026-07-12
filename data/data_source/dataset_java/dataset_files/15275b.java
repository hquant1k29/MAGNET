public class GPTCloneBench  {

public Serializable generate (SessionImplementor session, Object object) throws HibernateException  {
	
    Serializable output = null;
		
    try  {
		
        Statement setupStatement = session.connection().createStatement();
			
        try  {
			
            ResultSet rs = setupStatement.executeQuery("SELECT next_val FROM  " + DEFAULT_SEQ_NAME);
				
            output = rs.next() 
                      ? ("User" + String.format("%04d", rs.getInt(1))) 
                      : null;
				
        
			} catch (Exception x)  {
			
            setupStatement.execute("CREATE table " + DEFAULT_SEQ_NAME + " (next_val INT NOT NULL)");
				
            setupStatement.executeUpdate("INSERT INTO " + DEFAULT_SEQ_NAME + " VALUES(0)");
				
            setupStatement.executeUpdate("UPDATE " + DEFAULT_SEQ_NAME + " SET next_val=LAST_INSERT_ID(next_val+1)");
				
            ResultSet rs = setupStatement.executeQuery("SELECT next_val FROM  " + DEFAULT_SEQ_NAME);
				
            output = rs.next() 
                      ? ("User" + String.format("%04d", rs.getInt(1))) 
                      : null;
				
        
			}    
    
		} catch (SQLException sql)  {
		
        sql.printStackTrace();
			
    
		}
    return output;
		

	}


}