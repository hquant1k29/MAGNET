public class GPTCloneBench  {

public String generatePwd(int l)  {
	
    if (l <= 0) 
        throw new IllegalArgumentException();
		
    char[] buf = new char[l];
		
    for(int i=0;
		 i<l;
		 i++) {
		
        buf[i] = symbols[RANDOM.nextInt(symbols.length)];
			
    
		}
    return shuffle(new String(buf));
		

	}


}