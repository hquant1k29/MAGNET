public class GPTCloneBench  {

 public Serializable generate(SessionImplementor session, Object object) throws HibernateException  {
	
    Serializable result = null;
		
    Connection connection = null;
		
    Statement statement = null;
		
    ResultSet resultSet = null;
		
    String prefix = "emp";
		
    try  {
		
        connection = session.connection();
			
        statement = connection.createStatement();
			
        try  {
			
            resultSet = statement.executeQuery("SELECT nextid FROM my_seq");
				
        
			}
        catch (Exception e)  {
			
            System.out.println ("In catch, cause : Sequence is not available.");
				
            statement.execute ("CREATE table my_seq (nextid INT NOT NULL)");
				
            statement.executeUpdate ("INSERT INTO my_seq VALUES(0)");
				
            statement.executeUpdate ("UPDATE my_seq SET nextid=last_insert_id(nextid+1)");
				
            resultSet = statement.executeQuery ("SELECT nextid FROM my_seq");
				
        
			}
        if (resultSet.next())  {
			
            int nextValue = resultSet.getInt (1);
				
            String suffix = String.format ("%04d", nextValue);
				
            result = prefix.concat (suffix);
				
            System.out.println ("Custom generated sequence is : " + result);
				
        
			}
    
		} catch (SQLException e)  {
		
        e.printStackTrace ();
			
    
		}
    return result;
		

	}


}