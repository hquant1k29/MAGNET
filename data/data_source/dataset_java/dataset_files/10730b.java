public class GPTCloneBench  {

private void transform(HSSFCell oldCell, XSSFCell newCell)  {
	
    setCommentFromOld(oldCell, newCell);
		
    processCellStyle(oldCell, newCell);
		
    distributeCellValues(oldCell, newCell);
		

	}


}