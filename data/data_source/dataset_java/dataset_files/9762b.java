public class GPTCloneBench  {

public static void  shuffleArray3(int [] array)  {
	
    ArrayList<Integer> list = new ArrayList<Integer>();
		
    for(int i : array)
        list.add(i);
		
        
    Collections.shuffle(list);
		
    int i = 0;
		
    for(Integer num : list)
        array[i++] = num;
		

	}


}