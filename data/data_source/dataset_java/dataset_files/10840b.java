public class GPTCloneBench  {

public String nthShortWord(String[] words, int n)  {
	
    return IntStream.range(0, words.length).filter(i -> words[i].length() <= 3).mapToObj(i -> words[i]).limit(n).reduce((first, second) -> second).orElse("notFound");
		

	}


}