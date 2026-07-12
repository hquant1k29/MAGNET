public class GPTCloneBench  {

 public static void shuffle(int[] array)  {
	
    if(random == null) random = new Random();
		
    List<Integer> intList = Arrays.stream(array).boxed().collect(Collectors.toList());
		
    Collections.shuffle(intList, random);
		
    for (int i = 0;
		 i < array.length;
		 i++)  {
		
	   array[i] = intList.get(i);
			
    
		}

	}


}