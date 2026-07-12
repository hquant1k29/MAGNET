public class GPTCloneBench  {

public void deleteRecursive(File path)  {
	
    System.out.println ("Folder cleaning in process:" + path.toString ());
		
    Arrays.stream(path.listFiles()).forEach(file ->  {
		
        if (file.isDirectory())  {
			
            deleteRecursive(file);
				
        
			} else  {
			
            file.delete();
				
        
			}
    
		});
		
    path.delete();
		

	}


}