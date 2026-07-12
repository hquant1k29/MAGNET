public class GPTCloneBench  {

public static void main(String[] args)  {
	
    String str = new Scanner(System.in).nextLine();
		
    System.out.println(str.chars().boxed().collect(Collectors.toMap(k -> (char) k.intValue(), v -> 1, Integer::sum)));
		

	}


}