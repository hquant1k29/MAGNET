public class GPTCloneBench  {

 public void deleteRecursive (File dir)  {
	
		if (dir.isDirectory())  {
		
			System.out.println ("Cleaning out folder:" + dir.toString());
			
			for (File file : dir.listFiles())  {
			
				deleteRecursive(file);
				
				System.out.println ("Deleted "+ (file.isDirectory() ? "folder: " : "file: ") + file.toString());
				
			
			}
			dir.delete();
			
		
		} else  {
		
			System.out.println ("Deleted file:" + dir.toString());
			
			dir.delete();
			
		
		}
	

	}


}