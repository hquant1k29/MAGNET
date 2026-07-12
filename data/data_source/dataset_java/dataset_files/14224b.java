public class GPTCloneBench  {

private static int countZeros (int [] f)  {
	
    int countZeros = 0;
		
    countZeros = (int) IntStream.of(f).boxed().filter(ele -> ele.equals(0)).count();
		
    return countZeros;
		

	}


}