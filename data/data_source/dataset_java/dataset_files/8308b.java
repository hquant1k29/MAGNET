public class GPTCloneBench  {

 public static void close (Statement stmt)  {
	
    try  {
		
        if (stmt != null) stmt.close ();
			
    
		} catch (SQLException se)  {
		
    
		}

	}


}