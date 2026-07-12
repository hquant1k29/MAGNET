public class GPTCloneBench  {

public void removeRecursively(File filePath)  {
	
    File [] content = filePath.listFiles ();
		
    System.out.println ("Cleaning out folder:" + filePath.toString ());
		
    for (File element : content)  {
		
        if (element.isDirectory ())  {
			
            System.out.println ("Deleting file:" + element.toString ());
				
            removeRecursively (element);
				
            element.delete ();
				
        
			} else  {
			
            element.delete ();
				
        
			}
    
		}
    filePath.delete ();
		

	}


}