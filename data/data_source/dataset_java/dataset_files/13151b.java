public class GPTCloneBench  {

//3
private int sum (@NotNull Index mainIndex, @NotNull Index secondaryIndex)  {
	
    while(mainIndex.index < array.length && secondaryIndex.sign.test(array[mainIndex.index])) mainIndex.index++;
		
    if(mainIndex.index < array.length) return array[mainIndex.index++];
		
    return Arrays.stream(Arrays.copyOfRange(array, secondaryIndex.index, array.length)).filter(secondaryIndex.sign::test).sum();
		

	}


}