public class GPTCloneBench  {

private void transform (HSSFCell cellOld, XSSFCell cellNew)  {
	
    processCellComment(cellOld, cellNew);
		
    processCellStyle(cellOld, cellNew);
		
    processCellValue(cellOld, cellNew);
		

	}


}