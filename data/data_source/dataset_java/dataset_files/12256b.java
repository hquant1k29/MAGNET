public class GPTCloneBench  {

private void transform(XSSFWorkbook fromWorkbook, HSSFWorkbook toWorkbook, Integer hash, XSSFCellStyle formerStyle, HSSFCellStyle latterStyle)  {
	
    latterStyle.setAlignment(formerStyle.getAlignment());
		
    latterStyle.setBorderBottom(formerStyle.getBorderBottom());
		
    latterStyle.setDataFormat(this.transform(fromWorkbook, toWorkbook, formerStyle.getDataFormat()));
		
    latterStyle.setFillForegroundColor(formerStyle.getFillForegroundColor());
		
    latterStyle.setFillPattern(formerStyle.getFillPattern());
		
    this.styleMap.put(hash, latterStyle);
		

	}


}