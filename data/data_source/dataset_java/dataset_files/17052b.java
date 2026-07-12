public class GPTCloneBench  {

public static String numLetters(String s) {
	
    return IntStream.range('a', 'z'+1)
        .filter(i->s.indexOf(i)!=-1)
        .mapToObj(i->String.format("%d%c", s.length()-s.replaceAll(""+(char)i, "").length(), i))
        .collect(Collectors.joining());
		    

	}


}