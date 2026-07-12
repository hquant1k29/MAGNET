public class GPTCloneBench  {

 public static void close (Statement statement, ResultSet rs)  {
	
    try  {
		
        if (statement != null && rs != null) statement.close ();
			
    
		} catch (SQLException se)  {
		
    
		}

	}


}