public class GPTCloneBench  {

public static boolean contains(String a, String b)  {
	
    return b.chars().filter(i -> a.indexOf(i) < 0).count() == 0;
		

	}


}