public class GPTCloneBench  {

private void transform (HSSFWorkbook workbookOld, XSSFWorkbook workbookNew, Integer hash, HSSFCellStyle styleOld, XSSFCellStyle styleNew)  {
	
    styleNew.setAlignment(styleOld.getAlignment());
		
    styleNew.setBorderBottom(styleOld.getBorderBottom());
		
    styleNew.setBorderLeft(styleOld.getBorderLeft());
		
    styleNew.setBorderRight(styleOld.getBorderRight());
		
    styleNew.setBorderTop(styleOld.getBorderTop());
		
    short dataFormat=this.convertDataFormat(workbookOld, workbookNew, styleOld.getDataFormat());
		
    styleNew.setDataFormat(dataFormat);
		
    styleNew.setFillBackgroundColor(styleOld.getFillBackgroundColor());
		
    styleNew.setFillForegroundColor(styleOld.getFillForegroundColor());
		
    styleNew.setFillPattern(styleOld.getFillPattern());
		
    HSSFFont oldFont=styleOld.getFont(workbookOld);
		
    XSSFFont newFont=this.cloneFont(workbookNew, oldFont);
		
    styleNew.setFont(newFont);
		
    styleNew.setHidden(styleOld.getHidden());
		
    styleNew.setIndention(styleOld.getIndention());
		
    styleNew.setLocked(styleOld.getLocked());
		
    styleNew.setVerticalAlignment(styleOld.getVerticalAlignment());
		
    styleNew.setWrapText(styleOld.getWrapText());
		
    this.styleMap.put(hash,styleNew);
		

	}


}