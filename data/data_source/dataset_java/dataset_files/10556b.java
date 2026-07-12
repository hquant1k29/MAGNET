public class GPTCloneBench  {

public void deleteRecursive (File path)  {
	
    List<File> files = Arrays.asList(path.listFiles());
		
    files.stream().forEach(file ->  {
		
        if(file.isDirectory()) {
			
            deleteRecursive(file);
				
            System.out.println("Deleted directory: " + file.getName());
				
        
			}
        file.delete();
			
        System.out.println("Deleted file: " + file.getName());
			
    
		});
		
    path.delete();
		

	}


}