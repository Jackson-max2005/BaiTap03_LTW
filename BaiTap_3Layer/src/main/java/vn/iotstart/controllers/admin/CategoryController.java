package vn.iotstart.controllers.admin;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import  static vn.iotstart.ultils.Constant.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;
import vn.iotstart.models.CategoryModel;
import vn.iotstart.services.ICategoryService;
import vn.iotstart.services.impl.CategoryServiceImpl;
@MultipartConfig(fileSizeThreshold = 1024*1024, maxFileSize = 1024*1024*5, maxRequestSize = 1024*1024*5*5)
@WebServlet(urlPatterns = {"/admin/category","/admin/category/add","/admin/category/insert","/admin/category/edit","/admin/category/delete","/admin/category/search"})
public class CategoryController extends HttpServlet {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public ICategoryService cateService = new CategoryServiceImpl();
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String url = req.getRequestURI();
		req.setCharacterEncoding("UTF-8");
		resp.setCharacterEncoding("UTF-8");
		if(url.contains("add")) {
			req.getRequestDispatcher("/views/admin/category-add.jsp").forward(req, resp);
			
		}else if(url.contains("update")) {
			req.getRequestDispatcher("/views/admin/category-update.jsp").forward(req, resp);
		}
		else if(url.contains("edit")) {
			String id = req.getParameter("id");
			int idd = Integer.parseInt(id);
			CategoryModel category = cateService.findById(idd);
			req.setAttribute("cate", category);
			req.getRequestDispatcher("/views/admin/category-edit.jsp").forward(req, resp);
		}	
		else if(url.contains("delete")) {
			int id = Integer.parseInt(req.getParameter("id"));
			cateService.delete(id);
			resp.sendRedirect(req.getContextPath()+"/admin/category");
			
		}
		else if(url.contains("category")) {
			List<CategoryModel> list = cateService.findAll();
			req.setAttribute("listcate", list);
			req.getRequestDispatcher("/views/admin/category-list.jsp").forward(req, resp);
		}
		
			
	}
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String url = req.getRequestURI();
		req.setCharacterEncoding("UTF-8");
		resp.setCharacterEncoding("UTF-8");
		if(url.contains("insert")) {
			CategoryModel category = new CategoryModel();
			String categoryname = req.getParameter("categoryname");
			String status = req.getParameter("status");
			int statuss = Integer.parseInt(status);
			category.setCategoryname(categoryname);
			category.setStatus(statuss);
			String fname="";
			String uploadPath = UPLOAD_DIRECTORY; // C:\\upload
		    File uploadDir = new File(uploadPath);
		    if(!uploadDir.exists()) {
		    	uploadDir.mkdirs();
		    }
		    try {
		    	Part part = req.getPart("images");
		    	if (part.getSize() > 0) {
		            String filename = Paths.get(part.getSubmittedFileName()).getFileName().toString();
		            
		            //doi ten file
		            int index = filename.lastIndexOf(".");
		            String ext = filename.substring(index+1);
		            fname = System.currentTimeMillis() + "." + ext;
		            //upload file 
		            part.write( uploadPath + "/" +  fname);
		            //ghi ten file vao data
		            category.setImages(fname);
		            
		        }else {
		        	category.setImages("avata.png");
		        }
		    	
		    }catch(Exception e) {
		    	e.printStackTrace();
		    }
		  
		    
		   
		    cateService.insert(category);
		    resp.sendRedirect(req.getContextPath()+"/admin/category");
		} else if(url.contains("edit")) {
			int id = Integer.parseInt(req.getParameter("categoryid"));
			String categoryname = req.getParameter("categoryname");
			String status = req.getParameter("status");
			int statuss = Integer.parseInt(status);
		    CategoryModel category = new CategoryModel();
		    category.setCategoryid(id);
		    category.setCategoryname(categoryname);
		    category.setStatus(statuss);
		    //lưu hình ảnh cũ 
		    CategoryModel cateold = cateService.findById(id);
		    String imageold = cateold.getImages();
		    //Xử lí images
		    String fname="";
			String uploadPath = UPLOAD_DIRECTORY; // C:\\upload
		    File uploadDir = new File(uploadPath);
		    if(!uploadDir.exists()) {
		    	uploadDir.mkdirs();
		    }
		    try {
		    	Part part = req.getPart("images");
		    	if (part.getSize() > 0) {
		            String filename = Paths.get(part.getSubmittedFileName()).getFileName().toString();
		            
		            //doi ten file
		            int index = filename.lastIndexOf(".");
		            String ext = filename.substring(index+1);
		            fname = System.currentTimeMillis() + "." + ext;
		            //upload file 
		            part.write( uploadPath + "/" +  fname);
		            //ghi ten file vao data
		            category.setImages(fname);
		            
		        }else {
		        	category.setImages(imageold);
		        }
		    	
		    }catch(Exception e) {
		    	e.printStackTrace();
		    }
		    
		    
		    
		    cateService.update(category);
		    resp.sendRedirect(req.getContextPath()+"/admin/category");
			
		}
		
	}

}
