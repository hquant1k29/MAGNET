public class GPTCloneBench  {

public String getInput (String filename)  {
	
    try  {
		
        return new RandomAccessFile(filename, "r").readLine();
			
    
		} catch (IOException e)  {
		
    
		}
    return null;
		

	}


}