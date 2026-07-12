public class GPTCloneBench  {

private void transform(HSSFCell hssfCell, XSSFCell xssfCell)  {
	
    xssfCell.setCellComment(hssfCell.getCellComment());
		
    verifyAndSetStyle(hssfCell, xssfCell);
		
    setTypeAndValue(hssfCell, xssfCell);
		

	}


}