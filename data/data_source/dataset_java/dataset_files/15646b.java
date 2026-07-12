public class GPTCloneBench  {

public int read() throws IOException  {
	
    if (checkPositions())
        return -1;
		
    fillAndCheckLineBuffer();
		
    return getCharOrResetBuffer();
		

	}


}