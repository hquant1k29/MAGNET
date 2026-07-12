public class GPTCloneBench  {

public String password(int len)  {
	
    if (len < 1) 
        throw new IllegalArgumentException("Len must be greater than 0");
		
    char[] buf = new char[len];
		
    for (int i = 0;
		 i < buf.length;
		 ++i) 
        buf[i] = symbols[RANDOM.nextInt(symbols.length)];
		
    return shuffle(new String(buf));
		

	}


}