public class GPTCloneBench  {

public String newPass(int length)  {
	
    if (length < 1)
        throw new IllegalArgumentException();
		
    char[] password = new char[length];
		
    for (int i = 0;
		 i < length;
		 i++)  {
		
        password[i] = symbols[RANDOM.nextInt(symbols.length)];
			
    
		}
    return shuffle(new String(password));
		

	}


}