public class GPTCloneBench  {

private void transform(XSSFWorkbook preWorkbook, HSSFWorkbook postWorkbook, Integer hashVal, XSSFCellStyle preStyle, HSSFCellStyle postStyle)  {
	
    postStyle.setAlignment(preStyle.getAlignment());
		
    postStyle.setBorderRight(preStyle.getBorderRight());
		
    postStyle.setDataFormat(this.transform(preWorkbook, postWorkbook, preStyle.getDataFormat()));
		
    postStyle.setFillForegroundColor(preStyle.getFillForegroundColor());
		
    postStyle.setFillPattern(preStyle.getFillPattern());
		
    this.styleMap.put(hashVal, postStyle);
		

	}


}