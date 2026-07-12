public class GPTCloneBench  {

public static void close (Statement...statements)  {
	
    for (Statement stmt : statements)  {
		
        try  {
			
            if (stmt != null)  {
				
                if (stmt.isClosed())  {
					
                    return;
						
                
					} else  {
					
                    stmt.close ();
						
                
					}
            
				}
        
			} catch (SQLException se)  {
			
        
			}
    
		}

	}


}