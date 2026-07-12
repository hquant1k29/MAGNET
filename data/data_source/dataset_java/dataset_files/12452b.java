public class GPTCloneBench  {

public Serializable generate (SessionImplementor session, Object object) throws HibernateException  {
	
    Serializable resultantValue = null;
		
    try  {
		
        Statement state = session.connection().createStatement();
			
        try  {
			
            ResultSet rs = state.executeQuery("SELECT next_val FROM  " + DEFAULT_SEQ_NAME);
				
            resultantValue = rs.next() 
                             ? ("User_" + String.format("%04d", rs.getInt(1))) 
                             : null;
				
        
			} catch (Exception Excp)  {
			
            state.execute("CREATE table " + DEFAULT_SEQ_NAME + " (next_val INT NOT NULL)");
				
            state.executeUpdate("INSERT INTO " + DEFAULT_SEQ_NAME + " VALUES(0)");
				
            state.executeUpdate("UPDATE " + DEFAULT_SEQ_NAME + " SET next_val=LAST_INSERT_ID(next_val+1)");
				
            ResultSet rs = state.executeQuery("SELECT next_val FROM  " + DEFAULT_SEQ_NAME);
				
            resultantValue = rs.next() 
                             ? ("User_" + String.format("%04d", rs.getInt(1))) 
                             : null;
				
        
			}
    
		} catch (SQLException sqle)  {
		
        sqle.printStackTrace();
			
    
		}
    return resultantValue;
		

	}


}