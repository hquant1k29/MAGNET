public class GPTCloneBench  {

 public void deleteFoldersRecursively (File directory) {
	
    File[] c = directory.listFiles ();
		
    System.out.println ("Cleaning out folder:" + directory.toString ());
		
    for (File file : c ) {
		
        if (file.isDirectory())  {
			
            deleteRecursive(file);
				
            System.out.println("Deleting file: " + file.toString());
				
        
			} else  {
			
            file.delete();
				
        
			}
    
		}
    directory.delete();
		

	}


}