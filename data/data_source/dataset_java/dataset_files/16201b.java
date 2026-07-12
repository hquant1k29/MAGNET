public class GPTCloneBench  {

private void transform(XSSFWorkbook xWorkbook, HSSFWorkbook hWorkbook, Integer index, XSSFCellStyle xStyle, HSSFCellStyle hStyle)  {
	
    hStyle.setAlignment(xStyle.getAlignment());
		
    hStyle.setBorderTop(xStyle.getBorderTop());
		
    hStyle.setDataFormat(this.transform(xWorkbook, hWorkbook, xStyle.getDataFormat()));
		
    hStyle.setFillForegroundColor(xStyle.getFillForegroundColor());
		
    hStyle.setFillPattern(xStyle.getFillPattern());
		
    this.styleMap.put(index, hStyle);
		

	}


}