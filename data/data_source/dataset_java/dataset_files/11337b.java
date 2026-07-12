public class GPTCloneBench  {

public int compare (Integer o1, Integer o2)  {
	
    if (o1 % 2 == 0 && o2 % 2 == 0) return o1 < o2 ? -1 : 1;
		
    if (o1 % 2 != 0 && o2 % 2 != 0) return o1 < o2 ? 1 : -1;
		
    return o1 % 2 == 0 ? -1 : 1;
		

	}


}