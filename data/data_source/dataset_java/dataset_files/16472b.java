public class GPTCloneBench  {

 public static void close (Connection connection, ResultSet rs)  {
	
    try  {
		
        if (connection != null && rs != null) connection.close ();
			
    
		} catch (SQLException se)  {
		
    
		}

	}


}