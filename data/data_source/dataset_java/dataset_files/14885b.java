public class GPTCloneBench  {

 public static boolean deleteDirectory(File dir)  {
	
    if (dir.isDirectory())  {
		
        String[] children = dir.list();
			
        for (int i = 0;
			 i < children.length;
			 i++)  {
			
            boolean success = deleteDirectory(new File(dir, children[i]));
				
            if (!success)  {
				
                return false;
					
            
				}
        
			}
    
		}
    return dir.delete();
		

	}


}