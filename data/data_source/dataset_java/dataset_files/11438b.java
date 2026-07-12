public class GPTCloneBench  {

private void transform(HSSFCell hssfCell, XSSFCell xssfCell)  {
	
    adaptComment(hssfCell, xssfCell);
		
    handleStyle(hssfCell, xssfCell);
		
    distributeValue(hssfCell, xssfCell);
		

	}


}