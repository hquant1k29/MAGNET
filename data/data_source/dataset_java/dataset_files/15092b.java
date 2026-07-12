public class GPTCloneBench  {

 public static String merge(String... strings) {
	
    return IntStream.range(0, Arrays.stream(strings).mapToInt(String::length).max().getAsInt())
            .mapToObj(i -> Arrays.stream(strings).filter(s -> s.length() > i).map(s -> s.substring(i, i + 1)))
            .reduce(Stream::concat)
            .orElse(Stream.empty())
            .collect(Collectors.joining());
		

	}


}