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
			
            resultSet = statement.executeQuery("SELECT setval ('seq_id', coalesce(max(id)+1, 1), false) FROM my_data");
				
        
			}
        catch (Exception e)  {
			
            System.out.println ("In catch, cause : Sequence is not available.");
				
            statement.execute ("CREATE sequence seq_id");
				
            statement.executeUpdate ("ALTER SEQUENCE seq_id INCREMENT BY 1 START WITH 0");
				
            resultSet = statement.executeQuery ("SELECT setval ('seq_id', coalesce(max(id)+1, 1), false) FROM my_data");
				
        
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