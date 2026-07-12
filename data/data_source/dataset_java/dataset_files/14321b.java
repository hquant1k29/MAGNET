public class GPTCloneBench  {

public static void main(String[] args)  {
	
    String str = "hello this is is string";
		
    long count = Arrays.stream(str.split(" ")).filter(s-> "is".equals(s)).count();
		
    System.out.println(count);
		

	}


}