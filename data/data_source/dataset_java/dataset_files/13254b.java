public class GPTCloneBench  {

private void transform(XSSFWorkbook workbook1, HSSFWorkbook workbook2, Integer hashValue, XSSFCellStyle oldStyle, HSSFCellStyle newStyle)  {
	
    newStyle.setAlignment(oldStyle.getAlignment());
		
    newStyle.setBorderTop(oldStyle.getBorderTop());
		
    newStyle.setRotation(oldStyle.getRotation());
		
    newStyle.setDataFormat(this.transform(workbook1, workbook2, oldStyle.getDataFormat()));
		
    newStyle.setFillBackgroundColor(oldStyle.getFillBackgroundColor());
		
    newStyle.setFillPattern(oldStyle.getFillPattern());
		
    this.styleMap.put(hashValue, newStyle);
		

	}


}