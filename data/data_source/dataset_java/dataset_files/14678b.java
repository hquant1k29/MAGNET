public class GPTCloneBench  {

private void transform (HSSFCell cellOld, XSSFCell cellNew)  {
	
    cellNew.setCellComment(cellOld.getCellComment());
		
    int styleKey = cellOld.getCellStyle().hashCode();
		
    this.styleMap.computeIfAbsent(styleKey, k -> this.transformStyle(cellOld.getCellStyle(), workbookNew.createCellStyle()));
		
    cellNew.setCellStyle(this.styleMap.get(styleKey));
		
    this.setValueByType(cellOld, cellNew);
		

	}


}