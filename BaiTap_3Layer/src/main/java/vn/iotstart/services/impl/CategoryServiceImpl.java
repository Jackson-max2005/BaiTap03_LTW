package vn.iotstart.services.impl;


import java.util.List;


import vn.iotstart.dao.impl.CategoryDaoImpl;
import vn.iotstart.models.CategoryModel;
import vn.iotstart.services.ICategoryService;

public class CategoryServiceImpl implements ICategoryService {
	
	CategoryDaoImpl categoryDaoImpl = new CategoryDaoImpl();

	@Override
	public List<CategoryModel> findAll() {
		return categoryDaoImpl.findAll();
	}

	@Override
	public CategoryModel findById(int id) {
		
		return categoryDaoImpl.findById(id);
	}

	@Override
	public void insert(CategoryModel category) {
		 categoryDaoImpl.insert(category);
		
	}

	@Override
	public void update(CategoryModel category) {
		CategoryModel cate = new CategoryModel();
		cate = categoryDaoImpl.findById(category.getCategoryid());
		if(cate != null) {
			categoryDaoImpl.update(category);
		}
		
	}

	@Override
	public void delete(int id) {
		CategoryModel cate = new CategoryModel();
		cate = categoryDaoImpl.findById(cate.getCategoryid());
		if(cate != null) {
			categoryDaoImpl.delete(id);
		}
		
	}

	@Override
	public List<CategoryModel> findName(String keyword) {
		
		return categoryDaoImpl.findName(keyword);
	}
	
	

	

}
