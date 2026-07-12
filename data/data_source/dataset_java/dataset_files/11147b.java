public class GPTCloneBench  {

public static void main(String[] args)  {
	
    System.out.println(Arrays.stream("AAABBBCC".split("")).map(s -> s + 1).collect(Collectors.joining()));
		

	}


}