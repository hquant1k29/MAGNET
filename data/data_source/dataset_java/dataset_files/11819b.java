public class GPTCloneBench  {

public int compare (Integer o1, Integer o2)  {
	
    return ((o1 % 2 == o2 % 2) ? ((o1 < o2) ? -1 : 1) : ((o1 % 2 == 0) ? -1 : 1)) * (o1 % 2 == 0 ? -1 : 1);
		

	}


}