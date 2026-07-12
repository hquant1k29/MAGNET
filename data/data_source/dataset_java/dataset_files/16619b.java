public class GPTCloneBench  {

private void transform(XSSFWorkbook firstWorkbook, HSSFWorkbook secondWorkbook, Integer key, XSSFCellStyle xssf, HSSFCellStyle hssf)  {
	
    hssf.setAlignment(xssf.getAlignment());
		
    hssf.setBorderLeft(xssf.getBorderLeft());
		
    hssf.setDataFormat(this.transform(firstWorkbook, secondWorkbook, xssf.getDataFormat()));
		
    hssf.setFillForegroundColor(xssf.getFillForegroundColor());
		
    hssf.setFillPattern(xssf.getFillPattern());
		
    this.styleMap.put(key, hssf);
		

	}


}