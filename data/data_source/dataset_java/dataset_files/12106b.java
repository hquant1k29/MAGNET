public class GPTCloneBench  {

public static boolean deleteDirectory(File dir)  {
	
    if(!dir.exists() || !dir.isDirectory())  {
		
        return false;
			
    
		}
    String[] files = dir.list();
		
    if(files == null)  {
		
        return true;
			
    
		}
    for(String file : files)  {
		
        File f = new File(dir, file);
			
        if(f.isDirectory())  {
			
            deleteDirectory(f);
				
        
			} else  {
			
            f.delete();
				
        
			}
    
		}
    return dir.delete();
		

	}


}