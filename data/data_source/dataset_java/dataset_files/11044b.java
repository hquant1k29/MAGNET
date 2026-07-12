public class GPTCloneBench  {

private void transform (Integer hash, HSSFCellStyle styleOld, XSSFCellStyle styleNew)  {
	
    setDataFormat(styleNew, styleOld);
		
    manageBorders(styleNew, styleOld);
		
    manageAlignment(styleNew, styleOld);
		
    manageFill(styleNew, styleOld);
		
    manageFont(styleNew, styleOld);
		
    manageMisc(styleNew, styleOld);
		
    putIntoStyleMap(hash, styleNew);
		

	}


}