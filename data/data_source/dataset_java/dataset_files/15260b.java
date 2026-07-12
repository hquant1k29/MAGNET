public class GPTCloneBench  {

public String randomPassword(int len)  {
	
    if (len < 1)
        throw new IllegalArgumentException();
		
    char[] passwd = new char[len];
		
    IntStream.range(0, len).forEach(i -> passwd[i] = symbols[RANDOM.nextInt(symbols.length)]);
		
    return shuffle(new String(passwd));
		

	}


}