public class GPTCloneBench  {

public String generateRandomPassword(int len)  {
	
    if (len < 1)
        throw new IllegalArgumentException("Length must be greater than 0");
		
    char[] passwd = new char[len];
		
    for (int i = 0;
		 i < len;
		 ++i) 
        passwd[i] = symbols[RANDOM.nextInt(symbols.length)];
		
    return shuffle(new String(passwd));
		

	}


}