public class GPTCloneBench  {

public static String interleave(String you, String me)  {
	
    return IntStream.range(0, Math.max(you.length(), me.length())).boxed()
            .flatMap(i -> Stream.of(i < you.length() ? String.valueOf(you.charAt(i)) : "", i < me.length() ? String.valueOf(me.charAt(i)) : ""))
            .collect(Collectors.joining());
		

	}


}