public class GPTCloneBench  {

public static void close (Statement...statements)  {
	
    Arrays.stream(statements).filter(Objects::nonNull).forEach(statement ->  {
		
        try  {
			
            statement.close();
				
        
			} catch (SQLException e)  {
			
			}
    
		});
		

	}


}