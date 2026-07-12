public class GPTCloneBench  {

 	public void deleteRecursive (File path)  {
	
		if (path.isDirectory ())  {
		
			File[] childFiles = path.listFiles();
			
			for (File childFile : childFiles)  {
			
				deleteRecursive(childFile);
				
				System.out.println ("Deleted file:" + childFile.toString());
				
			
			}
			path.delete();
			
			System.out.println ("Cleaning out folder:" + path.toString());
			
		
		} else  {
		
			path.delete();
			
			System.out.println ("Deleted file:" + path.toString());
			
		
		}

	}


}