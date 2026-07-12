public class GPTCloneBench  {

private void transform(XSSFWorkbook oldWorkbook, HSSFWorkbook newWorkbook, Integer hashKey, XSSFCellStyle previousStyle, HSSFCellStyle nextStyle)  {
	
    nextStyle.setBorderLeft(previousStyle.getBorderLeft());
		
    nextStyle.setAlignment(previousStyle.getAlignment());
		
    nextStyle.setDataFormat(this.transform(oldWorkbook, newWorkbook, previousStyle.getDataFormat()));
		
    nextStyle.setFillBackgroundColor(previousStyle.getFillBackgroundColor());
		
    nextStyle.setFillPattern(previousStyle.getFillPattern());
		
    this.styleMap.put(hashKey, nextStyle);
		

	}


}