public class GPTCloneBench  {

 public void deleteRecursive (File path)  {
	
		System.out.println ("Cleaning out folder:" + path.toString());
		
		if (path.isFile())  {
		
			System.out.println ("Deleting file:" + path.toString());
			
			path.delete();
			
		
		} else if (path.isDirectory())  {
		
			for (File childFile : path.listFiles())  {
			
				deleteRecursive(childFile);
				
				System.out.println ("Deleted file:" + childFile.toString());
				
			
			}
			System.out.println ("Deleting folder:" + path.toString());
			
			path.delete();
			
		
		}    

	}


}