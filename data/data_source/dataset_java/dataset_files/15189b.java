public class GPTCloneBench  {

static void shuffleArray (int [] ar)  {
	
    List<Integer> list = Arrays.stream(ar).boxed().collect(Collectors.toList());
		
    Collections.shuffle(list);
		
    for (int i = 0;
		 i < ar.length;
		 i++)  {
		 ar[i] = list.get(i);
			 
		}

	}


}