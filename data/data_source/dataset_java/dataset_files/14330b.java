public class GPTCloneBench  {

private void transform (HSSFCell cellOld, XSSFCell cellNew)  {
	
    copyCellComments(cellOld, cellNew);
		
    transformCellStyle(cellOld, cellNew);
		
    cellValueCopy(cellOld, cellNew);
		

	}


}