public class GPTCloneBench  {

public static void listFilesForFolder(final File folder)  {
	
    Arrays.stream(folder.listFiles()).forEach(fileEntry ->  {
		
            if (fileEntry.isDirectory())  {
			
                listFilesForFolder(fileEntry);
				
            
			} else  {
			
                System.out.println(fileEntry.getName());
				
            
			}
        
		});
		

	}


}