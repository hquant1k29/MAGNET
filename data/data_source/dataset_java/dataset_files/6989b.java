public class GPTCloneBench  {

 public void deleteRecursive (File path)  {
	
		System.out.println ("Cleaning out folder:" + path.toString());
		
		for (File child : path.listFiles())  {
		
			if (child.isFile())  {
			
				System.out.println ("Deleting file:" + child.toString());
				
				child.delete();
				
			
			} else if (child.isDirectory())  {
			
				deleteRecursive(child);
				
				System.out.println ("Deleted folder:" + child.toString());
				
			
			}
		
		}
		path.delete();
		

	}


}