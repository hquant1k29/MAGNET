public class GPTCloneBench  {

public static void close (Statement...statements)  {
	
    Stream.of(statements).filter(Objects::nonNull).forEach(stmt ->  {
		 
        try  {
			
            stmt.close ();
				
        
			} catch (SQLException se)  {
			
        
			} 
    
		});
		

	}


}