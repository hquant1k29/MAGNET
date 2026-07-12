public class GPTCloneBench  {

static long countLines(InputStream is) throws IOException  {
	
    long counter = 0;
		
    int readByte;
		
    while((readByte = is.read()) != -1)
        if(readByte == '\n')
            counter++;
		
    return counter;
		

	}


}