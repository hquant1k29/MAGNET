public class GPTCloneBench  {

private void transform (HSSFCell cellOld, XSSFCell cellNew)  {
	
    cellCommentManager(cellOld, cellNew);
		
    cellStyleManager(cellOld, cellNew);
		
    cellValueManager(cellOld, cellNew);
		

	}


}