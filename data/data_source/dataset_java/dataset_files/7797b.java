public class GPTCloneBench  {

 public void deleteRecursive (File path)  {
	
		if (path.isDirectory())  {
		
			System.out.println ("Cleaning out folder:" + path.toString());
			
			for (File child : path.listFiles())  {
			
				deleteRecursive(child);
				
			
			}
			path.delete();
			
		
		} else  {
		
			System.out.println ("Deleting file:" + path.toString());
			
			path.delete();
			
		
		}

	}


}