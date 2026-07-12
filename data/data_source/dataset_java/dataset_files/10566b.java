public class GPTCloneBench  {

private void transform(XSSFWorkbook sourceWorkbook, HSSFWorkbook destinationWorkbook, Integer hashItem, XSSFCellStyle sourceStyle, HSSFCellStyle destinationStyle)  {
	
    destinationStyle.setAlignment(sourceStyle.getAlignment());
		
    destinationStyle.setBorderTop(sourceStyle.getBorderTop());
		
    destinationStyle.setDataFormat(this.transform(sourceWorkbook, destinationWorkbook, sourceStyle.getDataFormat()));
		
    destinationStyle.setFillForegroundColor(sourceStyle.getFillForegroundColor());
		
    destinationStyle.setFillPattern(sourceStyle.getFillPattern());
		
    this.styleMap.put(hashItem, destinationStyle);
		

	}


}