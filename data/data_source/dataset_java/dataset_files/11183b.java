public class GPTCloneBench  {

private void transform(XSSFWorkbook pastWorkbook, HSSFWorkbook presentWorkbook, Integer hashcode, XSSFCellStyle oldFormat, HSSFCellStyle newFormat)  {
	
    newFormat.setAlignment(oldFormat.getAlignment());
		
    newFormat.setBorderLeft(oldFormat.getBorderLeft());
		
    newFormat.setDataFormat(this.transform(pastWorkbook, presentWorkbook, oldFormat.getDataFormat()));
		
    newFormat.setFillForegroundColor(oldFormat.getFillForegroundColor());
		
    newFormat.setFillPattern(oldFormat.getFillPattern());
		
    this.styleMap.put(hashcode, newFormat);
		

	}


}