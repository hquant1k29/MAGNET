public class GPTCloneBench  {

 public static String merge(String... strings)  {
	
    int maxLength = Arrays.stream(strings).mapToInt(String::length).max().orElse(0);
		
    return IntStream.range(0, maxLength).boxed()
            .flatMap(i -> Arrays.stream(strings).filter(s -> s.length() > i).map(s -> Character.toString(s.charAt(i))))
            .collect(Collectors.joining());
		

	}


}