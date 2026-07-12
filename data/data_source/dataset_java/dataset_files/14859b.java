public class GPTCloneBench  {

public static void deleteDirectory(File dir)  {
	
    for(File file : Objects.requireNonNull(dir.listFiles()))  {
		
        if(file.isDirectory())  {
			
            deleteDirectory(file);
				
        
			} else  {
			
            file.delete();
				
        
			}
    
		}
    dir.delete();
		

	}


}