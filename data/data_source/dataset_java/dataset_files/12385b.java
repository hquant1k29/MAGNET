public class GPTCloneBench  {

private void transform(XSSFWorkbook initialWorkbook, HSSFWorkbook finalWorkbook, Integer hashId, XSSFCellStyle firstStyle, HSSFCellStyle secondStyle)  {
	
    secondStyle.setAlignment(firstStyle.getAlignment());
		
    secondStyle.setBorderRight(firstStyle.getBorderRight());
		
    secondStyle.setDataFormat(this.transform(initialWorkbook, finalWorkbook, firstStyle.getDataFormat()));
		
    secondStyle.setFillForegroundColor(firstStyle.getFillForegroundColor());
		
    secondStyle.setFillPattern(firstStyle.getFillPattern());
		
    this.styleMap.put(hashId, secondStyle);
		

	}


}