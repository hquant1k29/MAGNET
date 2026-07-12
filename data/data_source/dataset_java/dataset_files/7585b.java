public class GPTCloneBench  {

 public void recursiveDelete(File path)  {
	
    for (File file : path.listFiles())  {
		
        System.out.println("Cleaning out folder: " + path.toString());
			
        if (file.isDirectory())  {
			
            deleteRecursive(file);
				
            System.out.println("Deleting file: " + file.toString());
				
        
			} else  {
			
            file.delete();
				
        
			}
    
		}
    path.delete();
		

	}


}