public class GPTCloneBench  {

  public static void close (Connection...connections)  {
	
    for (Connection conn : connections)  {
		
        try  {
			
            if (conn != null) conn.close ();
				
        
			} catch (SQLException se)  {
			
        
			}
    
		}

	}


}