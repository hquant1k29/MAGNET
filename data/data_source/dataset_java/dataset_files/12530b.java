public class GPTCloneBench  {

public ResponseEntity<?> match(@PathVariable String matchId,@RequestBody String body, HttpServletRequest request, HttpServletResponse response)  {
	
    Product product = productService.getProduct(request.getProductId())
            .orElseThrow(() -> new BadRequestException("Invalid product ID"));
		
    
    return ResponseEntity.ok(product);
		

	}


}