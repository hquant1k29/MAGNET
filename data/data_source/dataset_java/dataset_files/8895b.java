public class GPTCloneBench  {

public static void close (Statement...statements)  {
	
    ListIterator<Statement> iterator = Arrays.asList(statements).listIterator();
		
    while (iterator.hasNext())  {
		
        try  {
			
            Statement stmt = iterator.next();
				
            if (stmt != null) stmt.close ();
				
        
			} catch (SQLException se)  {
			
        
			}
    
		}

	}


}