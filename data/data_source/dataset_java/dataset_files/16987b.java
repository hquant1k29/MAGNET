public class GPTCloneBench  {

public void deleteRecursive(File path)  {
	
    File[] list = path.listFiles();
		
    for(int i = 0;
		 i < list.length;
		 i++)  {
		
        if(list[i].isDirectory()) {
			
            deleteRecursive (list[i]);
				
        
			}
        list[i].delete();
			
    
		}
    path.delete ();
		
    System.out.println ("Deleting folder:" + path.toString ());
		

	}


}