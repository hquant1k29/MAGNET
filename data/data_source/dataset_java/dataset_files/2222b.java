public class GPTCloneBench  {

 public void deleteFolders(File path)  {
	
    File [] c = path.listFiles ();
		
    System.out.println("Cleaning out folder: " + path.toString());
		
    for (File file : c) {
		
        if (file.isDirectory()) {
			
            deleteRecursive(file);
				
            System.out.println("Deleting file: " + file.toString());
				
        
			} else {
			
            file.delete();
				
        
			}
    
		}
    path.delete();
		

	}


}