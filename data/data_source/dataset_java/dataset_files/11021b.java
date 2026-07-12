public class GPTCloneBench  {

//8
private int sum (@NotNull Index mainIndex, @NotNull Index secondaryIndex)  {
	
    while(mainIndex.index < array.length && secondaryIndex.sign.test(array[mainIndex.index])) mainIndex.index++;
		
    if(mainIndex.index >= array.length) 
        return IntStream.range(secondaryIndex.index, array.length).filter(i -> secondaryIndex.sign.test(array[i])).sum();
		
    return array[mainIndex.index++];
		

	}


}