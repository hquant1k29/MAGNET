public class GPTCloneBench  {

private void transform (HSSFCell cellOld, XSSFCell cellNew)  {
	
    cellNew.setCellComment (cellOld.getCellComment ());
		
    utilizeStyle(cellOld, cellNew);
		
    utilizeValue(cellOld, cellNew);
		

	}


}