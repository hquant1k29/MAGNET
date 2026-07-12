public class GPTCloneBench  {

public static void close (Statement...params)  {
	
    for (Statement stmt : params)  {
		
        if (stmt != null)  {
			
            try  {
				
                stmt.close ();
					
            
				} catch (SQLException err)  {
				
            
				}
        
			}
    
		}

	}


}