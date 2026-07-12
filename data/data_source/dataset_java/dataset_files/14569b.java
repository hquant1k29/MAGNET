public class GPTCloneBench  {

public String getPassword(int len)  {
	
    if (len < 1)
        throw new IllegalArgumentException();
		
    char[] pass = new char[len];
		
    for (int i = 0;
		 i < len;
		 i++)
        pass[i] = symbols[RANDOM.nextInt(symbols.length)];
		
    return shuffle(new String(pass));
		

	}


}