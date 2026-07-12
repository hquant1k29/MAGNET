public class GPTCloneBench  {

private void transform(HSSFCell oldCell, XSSFCell newCell)  {
	
    applyComment(oldCell, newCell);
		
    mapStyles(oldCell, newCell);
		
    assignDataType(oldCell, newCell);
		

	}


}