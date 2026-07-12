public class GPTCloneBench  {

private void transform(XSSFWorkbook xssfWorkbook, HSSFWorkbook hssfWorkbook, Integer hashCode, XSSFCellStyle xssfStyle, HSSFCellStyle hssfStyle)  {
	
    hssfStyle.setAlignment(xssfStyle.getAlignment());
		
    hssfStyle.setLocked(xssfStyle.getLocked());
		
    hssfStyle.setDataFormat(this.transform(xssfWorkbook, hssfWorkbook, xssfStyle.getDataFormat()));
		
    hssfStyle.setVerticalAlignment(xssfStyle.getVerticalAlignment());
		
    hssfStyle.setFillPattern(xssfStyle.getFillPattern());
		
    this.styleMap.put(hashCode, hssfStyle);
		

	}


}