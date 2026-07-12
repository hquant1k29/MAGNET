public class GPTCloneBench  {

//9
private int sum (@NotNull Index mainIndex, @NotNull Index secondaryIndex)  {
	
    for(;
		 mainIndex.index < array.length && secondaryIndex.sign.test(array[mainIndex.index]);
		 mainIndex.index++);
		
    return mainIndex.index < array.length ? array[mainIndex.index++] :
            IntStream.range(secondaryIndex.index, array.length).filter(i -> secondaryIndex.sign.test(array[i])).sum();
		

	}


}