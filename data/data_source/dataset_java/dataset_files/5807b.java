public class GPTCloneBench  {

private void transform(HSSFWorkbook workbookOld, XSSFWorkbook workbookNew, Integer hash, HSSFCellStyle styleOld, XSSFCellStyle styleNew)  {
	
    styleNew.setAlignment(styleOld.getAlignment());
		
    styleNew.setBorderBottom(styleOld.getBorderBottom());
		
    styleNew.setBorderLeft(styleOld.getBorderLeft());
		
    styleNew.setBorderRight(styleOld.getBorderRight());
		
    styleNew.setBorderTop(styleOld.getBorderTop());
		
    styleNew.setDataFormat(this.transform(workbookOld, workbookNew, styleOld.getDataFormat()));
		
    styleNew.setFillBackgroundColor(styleOld.getFillBackgroundColor());
		
    styleNew.setFillForegroundColor(styleOld.getFillForegroundColor());
		
    styleNew.setFillPattern(styleOld.getFillPattern());
		
    styleNew.setFont(this.transform(workbookNew, styleOld.getFont(workbookOld)));
		
    styleNew.setHidden(styleOld.getHidden());
		
    styleNew.setIndention(styleOld.getIndention());
		
    styleNew.setLocked(styleOld.getLocked());
		
    styleNew.setVerticalAlignment(styleOld.getVerticalAlignment());
		
    styleNew.setWrapText(styleOld.getWrapText());
		
    this.styleMap.put(hash, styleNew);
		
    styleNew.setQuotePrefixed(styleOld.getQuotePrefixed());
		
    styleNew.setRotation(styleOld.getRotation());
		
    styleNew.setShrinkToFit(styleOld.getShrinkToFit());
		
    styleNew.setLeftBorderColor(styleOld.getLeftBorderColor());
		
    styleNew.setRightBorderColor(styleOld.getRightBorderColor());
		
    styleNew.setTopBorderColor(styleOld.getTopBorderColor());
		
    styleNew.setBottomBorderColor(styleOld.getBottomBorderColor());
		

	}


}