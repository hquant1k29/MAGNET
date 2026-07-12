public class GPTCloneBench  {

private int readByteFromPos() throws IOException  {
	
    in.seek(currentPos++);
		
    return in.readByte();
		

	}


}