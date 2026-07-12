public class GPTCloneBench  {

 public static String merge(String... strings)  {
	
    return IntStream.range(0, Arrays.stream(strings).mapToInt(String::length).max().orElse(0))
            .mapToObj(i -> Arrays.stream(strings).filter(s -> i < s.length()).map(s -> s.charAt(i)))
            .flatMap(Stream::of)
            .map(Objects::toString)
            .collect(Collectors.joining());
		

	}


}