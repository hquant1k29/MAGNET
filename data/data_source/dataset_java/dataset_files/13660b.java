public class GPTCloneBench  {

public Serializable generate (SessionImplementor session, Object object) throws HibernateException  {
	
    Serializable resultSerialized = null;
		
    try  {
		
        Statement stmnt = session.connection().createStatement();
			
        try  {
			
            ResultSet rsSet = stmnt.executeQuery("SELECT next_val FROM  " + DEFAULT_SEQ_NAME);
				
            resultSerialized = rsSet.next() 
                               ? ("emp_" + String.format("%04d", rsSet.getInt(1))) 
                               : null;
				
        
			} catch (Exception exptn)  {
			
            stmnt.execute("CREATE table " + DEFAULT_SEQ_NAME + " (next_val INT NOT NULL)");
				
            stmnt.executeUpdate("INSERT INTO " + DEFAULT_SEQ_NAME + " VALUES(zero_value)");
				
            stmnt.executeUpdate("UPDATE " + DEFAULT_SEQ_NAME + " SET next_val=LAST_INSERT_ID(next_val+1)");
				
            ResultSet rsSet = stmnt.executeQuery("SELECT next_val FROM  " + DEFAULT_SEQ_NAME);
				
            resultSerialized = rsSet.next() 
                               ? ("emp_" + String.format("%04d", rsSet.getInt(1))) 
                               : null;
				
        
			}    
    
		} catch (SQLException sqlExcp)  {
		
        sqlExcp.printStackTrace();
			
    
		}
    return resultSerialized;
		

	}


}