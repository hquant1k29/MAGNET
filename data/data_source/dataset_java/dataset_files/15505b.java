public class GPTCloneBench  {

private static int countZeros (int [] f)  {
	
    return (int) Arrays.stream(f).filter(num -> num == 0).count();
		

	}


}