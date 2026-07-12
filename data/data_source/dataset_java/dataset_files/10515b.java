public class GPTCloneBench  {

public Serializable generate (SessionImplementor session, Object object) throws HibernateException  {
	
    Serializable outputValue = null;
		
    try  {
		
        Statement statementObject = session.connection().createStatement();
			
        try  {
			
            ResultSet resultSetObject = statementObject.executeQuery("SELECT next_val FROM  " + DEFAULT_SEQ_NAME);
				
            outputValue = resultSetObject.next() 
                           ? ("data" + String.format("%04d", resultSetObject.getInt(1))) 
                           : null;
				
        
			} catch (Exception Y)  {
			
            statementObject.execute("CREATE table " + DEFAULT_SEQ_NAME + " (next_val INT NOT NULL)");
				
            statementObject.executeUpdate("INSERT INTO " + DEFAULT_SEQ_NAME + " VALUES(initial_val)");
				
            statementObject.executeUpdate("UPDATE " + DEFAULT_SEQ_NAME + " SET next_val=LAST_INSERT_ID(next_val+1)");
				
            ResultSet resultSetObject = statementObject.executeQuery("SELECT next_val FROM  " + DEFAULT_SEQ_NAME);
				
            outputValue = resultSetObject.next() 
                           ? ("data" + String.format("%04d", resultSetObject.getInt(1))) 
                           : null;
				
        
			} 
    
		} catch (SQLException sqlExcept)  {
		
        sqlExcept.printStackTrace();
			
    
		}
    return outputValue;
		

	}


}