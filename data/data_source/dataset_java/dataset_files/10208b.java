public class GPTCloneBench  {

private static int countZeros (int [] f)  {
	
    List<Integer> list = Arrays.stream(f).boxed().collect(Collectors.toList());
		
    return Collections.frequency(list, 0);
		

	}


}