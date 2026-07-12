public class GPTCloneBench  {

public static void close (Statement...stmts)  {
	
    for (Statement stmt : stmts)  {
		
        if (stmt != null) try  {
			
            stmt.close ();
				
        
			} catch (SQLException se)  {
			
        
			}
    
		}

	}


}