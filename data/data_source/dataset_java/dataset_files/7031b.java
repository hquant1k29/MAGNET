public class GPTCloneBench  {

 public void deleteRecursive(File path)  {
	
		System.out.println("Cleaning out folder: " + path.toString());
		
		for (File child : path.listFiles())  {
		
			if (child.isDirectory())  {
			
				deleteRecursive(child);
				
				System.out.println("Deleted file: " + child.toString());
				
			
			} else  {
			
				child.delete();
				
				System.out.println("Deleted file: " + child.toString());
				
			
			}
		
		}
		path.delete();
		

	}


}