public class GPTCloneBench  {

public ResponseEntity<?> match(@PathVariable String matchId, @RequestBody String body, HttpServletRequest request, HttpServletResponse response)  {
	
    try  {
		
        Product p = service.locateProduct(request.getProductId());
			
        return ResponseEntity.status(HttpStatus.OK).body(p);
			
    
		} catch (Exception ex)  {
		
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Error fetching product");
			
    
		}

	}


}