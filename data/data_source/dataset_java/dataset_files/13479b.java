public class GPTCloneBench  {

public static void main(String[] args)  {
	
    StringBuilder sb = new StringBuilder();
		
    new Scanner("AAABBBCC").tokens().forEach(token -> sb.append(token).append(1));
		
    System.out.println(sb.toString());
		

	}


}