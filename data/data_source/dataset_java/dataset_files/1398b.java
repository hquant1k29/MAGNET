public class GPTCloneBench  {

  public static void close (ResultSet...rsets)  {
	
    for (ResultSet rset : rsets)  {
		
        try  {
			
            if (rset != null) rset.close ();
				
        
			} catch (SQLException se)  {
			
        
			}
    
		}

	}


}