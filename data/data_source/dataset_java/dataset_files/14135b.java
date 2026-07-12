public class GPTCloneBench  {

 public static void close (Connection connection, Statement stmt)  {
	
    try  {
		
        if (connection != null && stmt != null) connection.close ();
			
    
		} catch (SQLException se)  {
		
    
		}

	}


}