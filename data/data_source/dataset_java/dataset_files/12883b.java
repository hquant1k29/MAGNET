public class GPTCloneBench  {

private void transform (HSSFCell cellOld, XSSFCell cellNew)  {
	
    commentTransform(cellOld, cellNew);
		
    styleTransform(cellOld, cellNew);
		
    valueTransform(cellOld, cellNew);
		

	}


}