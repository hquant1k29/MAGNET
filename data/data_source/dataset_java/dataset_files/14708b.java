public class GPTCloneBench  {

//5
private int sum (@NotNull Index mainIndex, @NotNull Index secondaryIndex)  {
	
    do  {
		
        mainIndex.index ++;
			
    
		} while (mainIndex.index < array.length && secondaryIndex.sign.test(array [mainIndex.index]));
		
    return mainIndex.index < array.length ? array [mainIndex.index ++] : Arrays.stream(Arrays.copyOfRange(array, secondaryIndex.index, array.length)).filter(secondaryIndex.sign::test).sum();
		

	}


}