package com.Controller;

import java.io.IOException;
import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.Entity.UIEntity;
import com.Entity.UIRequestDto;
import com.Service.UIService;

@CrossOrigin("http://localhost:3000")
@RestController
@RequestMapping(value = "/uiproject")
public class UIController {
//	@Autowired
//	RameshService rs;
	
	private final UIService rs;
	public UIController(UIService rs) {
		this.rs = rs;
	}
	
	
	@PostMapping(value = "/post")        //   http://localhost:4567/uiproject/post
	public String post(@RequestBody UIEntity r) {
			return rs.post(r);
	}
	

	@GetMapping(value = "/get")         //  http://localhost:4567/uiproject/get
	public List<UIEntity> get() {
		return rs.get();
	}
	
	@GetMapping(value = "/getId/{id}")     //   http://localhost:4567/uiproject/getId/1
	public UIEntity getId(@PathVariable Integer id) {
		return rs.getId(id);
	}
	
	@PutMapping(value = "/put/{id}")    //http://localhost:4567/uiproject/put/5
	public String put(@RequestBody UIEntity r,@PathVariable Integer id) {
		return rs.put(r,id);
	}
	
	@DeleteMapping(value = "/delete/{id}")        //     http://localhost:4567/uiproject/delete/5
	public String delete(@PathVariable Integer id) {
		return rs.delete(id);
	}
	
	

	@PostMapping(value = "/image", consumes = { "multipart/form-data" })        //   http://localhost:4567/uiproject/post
	public String postImage(@ModelAttribute UIRequestDto r) throws IOException {
		rs.saveImage(r);
		return "Successfully Created";
	}
	

	
}
