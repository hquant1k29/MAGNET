public class GPTCloneBench  {

public static boolean isPermutation(String s1, String s2)  {
	
    int check_sum = 0;
		
    for(char c : s1.toCharArray()) check_sum += c;
		
    for(char c : s2.toCharArray()) check_sum -= c;
		
    return check_sum == 0;
		

	}


}