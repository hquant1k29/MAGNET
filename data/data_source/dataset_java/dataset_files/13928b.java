public class GPTCloneBench  {

 public static int mode(int[][] arr)  {
	
    ArrayList<Integer> list = new ArrayList<Integer>();
		
    Arrays.stream(arr).forEachOrdered(i -> Arrays.stream(i).forEachOrdered(list::add));
		
    int[] vector = list.stream().mapToInt(Integer::intValue).toArray();
		

	}


}