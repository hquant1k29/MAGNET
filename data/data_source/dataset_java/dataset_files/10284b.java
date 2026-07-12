public class GPTCloneBench  {

public String passGenerate(int l)  {
	
    if (l < 1) 
        throw new IllegalArgumentException();
		
    char[] c = new char[l];
		
    for (int i = 0;
		 i < l;
		 i++)  {
		
        c[i] = symbols[RANDOM.nextInt(symbols.length)];
			
    
		}
    return shuffle(String.valueOf(c));
		

	}


}