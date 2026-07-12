public class GPTCloneBench  {

public String nthShortWord (String [] words, int n)  {
	
    return Arrays.stream(words).filter(w -> w.length() <= 3).skip(n - 1).findFirst().orElse("notFound");
		

	}


}