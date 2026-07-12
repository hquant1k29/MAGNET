public class GPTCloneBench  {

private void transform (HSSFCell cellOld, XSSFCell cellNew)  {
	
    adaptCellComment(cellOld, cellNew);
		
    handleCellStyle(cellOld, cellNew);
		
    setCellValue(cellOld, cellNew);
		

	}


}