public class GPTCloneBench  {

 public static void duplication()  {
	
    int[] array = IntStream.generate(() -> new Random().nextInt(100) + 1).distinct().limit(20).toArray();
		

	}


}