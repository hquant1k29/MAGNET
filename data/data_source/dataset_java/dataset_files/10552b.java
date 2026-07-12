public class GPTCloneBench  {

public static void close (Statement...statements)  {
	
    for (int i = 0;
		 i < statements.length;
		 i++)  {
		
        if (statements[i] != null)  {
			
            try  {
				
                statements[i].close();
					
            
				} catch (SQLException e)  {
				 
				}
        
			}
    
		}

	}


}