public class GPTCloneBench  {

 public static void shuffle (int [] array)  {
	
    if(random == null) random = new Random();
		
    IntStream.range(0, array.length - 1).forEach(i-> swap(array, i, i + random.nextInt(array.length - i)));
		

	}


}