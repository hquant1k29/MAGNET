public class GPTCloneBench  {

 public void deleteRecursive (File path)  {
	
		File[] childrenFiles = path.listFiles();
		
		if (childrenFiles.length > 0)  {
		
			for (File childFile : childrenFiles)  {
			
				System.out.println ("Cleaning out folder:" + path.toString());
				
				deleteRecursive(childFile);
				
				System.out.println ("Deleted file:" + childFile.toString());
				
			
			}
		
		}
		System.out.println ("Deleting folder:" + path.toString());
		
		path.delete();
		

	}


}