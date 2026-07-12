public class GPTCloneBench  {

public static void main(String[] args)  {
	
    System.out.println(new StringBuilder("AAABBBCC").chars().reduce("", (sb, c) -> sb.append((char) c).append(1)));
		

	}


}