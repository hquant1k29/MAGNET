public class GPTCloneBench  {

public static void close (Statement...statements)  {
	
    Iterator<Statement> iterator = Arrays.asList(statements).iterator();
		
    while (iterator.hasNext())  {
		
        try  {
			
            Statement stmt = iterator.next();
				
            if (stmt != null) stmt.close ();
				
        
			} catch (SQLException se)  {
			
        
			}
    
		}

	}


}