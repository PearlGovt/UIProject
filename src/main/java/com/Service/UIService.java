package com.Service;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.multipart.MultipartFile;

import com.Entity.UIEntity;
import com.Entity.UIRequestDto;
import com.Repository.UIRepository;

@Service
public class UIService {
	
//	@Autowired
//	RameshRepository rr;
	
	private final UIRepository rr;
	public UIService(UIRepository rr) {
		this.rr = rr;
	}
	
	
	public String post(UIEntity r) {
		rr.save(r);
		return "Post  Data Successfully";
		
	}
	
	public List<UIEntity> get() {
		return rr.findAll();
	}
	
	public UIEntity getId(Integer id) {
		return rr.findById(id).orElse(null);
	}
	
	
	public String put(UIEntity r, Integer id) {
		UIEntity x = rr.findById(id).orElse(null);
		
		x.setName(r.getName());
		x.setSalary(r.getSalary());
		x.setCity(r.getCity());
		x.setTotalAmount(r.getTotalAmount());
		rr.save(x);
		return "Put Successfully";
		
	}
	public String delete(Integer id) {
		rr.deleteById(id);
		return "Id Successfully Deleted";
	}
	
	
	
	public void saveImage(UIRequestDto r) throws IOException {
		File directory = new File("C:\\Users\\dell\\OneDrive\\Documents\\uploads");
        if (!directory.exists()) {
            directory.mkdirs();
        }

        // File path
        String filePath = "C:\\Users\\dell\\OneDrive\\Documents\\uploads" + File.separator + r.getImage().getOriginalFilename();
        Files.copy(r.getImage().getInputStream(), Paths.get(filePath), StandardCopyOption.REPLACE_EXISTING);
        UIEntity entity = new UIEntity();
        entity.setName(r.getName());
        entity.setCity(r.getCity());
        entity.setSalary(r.getSalary());
        entity.setTotalAmount(r.getTotalAmount());
        entity.setPath(filePath);
        rr.save(entity);
	}
	
//	public String image(@PathVariable MultipartFile file) {
//		
//		  String filePath = "C:\\Users\\dell\\OneDrive\\Documents\\uploads";
//		  
//	        Files.copy(file.getInputStream(), Paths.get(filePath), StandardCopyOption.REPLACE_EXISTING);
//	        return "ok";
//	}
	


}
