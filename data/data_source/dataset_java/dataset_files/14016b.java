public class GPTCloneBench  {

public Serializable generate (SessionImplementor session, Object object) throws HibernateException  {
	
    Serializable generatedSerial = null;
		
    try  {
		
        Statement stmt = session.connection().createStatement();
			
        try  {
			
            ResultSet resultSet = stmt.executeQuery("SELECT next_val FROM  " + DEFAULT_SEQ_NAME);
				
            generatedSerial = resultSet.next() 
                              ? "emp".concat(String.format("%04d", resultSet.getInt(1))) 
                              : null;
				
        
			} catch (Exception e)  {
			
            stmt.execute("CREATE table " + DEFAULT_SEQ_NAME + " (next_val INT NOT NULL)");
				
            stmt.executeUpdate("INSERT INTO " + DEFAULT_SEQ_NAME + " VALUES(0)");
				
            stmt.executeUpdate("UPDATE " + DEFAULT_SEQ_NAME + " SET next_val=LAST_INSERT_ID(next_val+1)");
				
            ResultSet rs = stmt.executeQuery("SELECT next_val FROM  " + DEFAULT_SEQ_NAME);
				
            generatedSerial = rs.next() 
                              ? "emp".concat(String.format("%04d", rs.getInt(1))) 
                              : null;
				
        
			}   
    
		} catch (SQLException sqle)  {
		
        sqle.printStackTrace();
			
    
		}
    return generatedSerial;
		

	}


}