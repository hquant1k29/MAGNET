public class GPTCloneBench  {

static void merge(int[] a, int[] l, int[] r)  {
	
    IntStream.concat(Arrays.stream(l), Arrays.stream(r)).sorted().toArray();
		

	}


}