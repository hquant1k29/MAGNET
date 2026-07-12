public class GPTCloneBench  {

public String createRandomPass(int size)  {
	
    if (size < 1)
        throw new IllegalArgumentException("Size must be greater than 0");
		
    char[] buffer = new char[size];
		
    IntStream.range(0, size).forEach(i -> buffer[i] = symbols[RANDOM.nextInt(symbols.length)]);
		
    return shuffle(new String(buffer));
		

	}


}