package vn.iotstart.dao.impl;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import vn.iotstart.configs.DBConnectSQLServer;
import vn.iotstart.dao.ICategoryDao;
import vn.iotstart.models.CategoryModel;


public class CategoryDaoImpl extends DBConnectSQLServer implements ICategoryDao {
	public Connection conn = null;
	public PreparedStatement ps = null;
	public ResultSet rs = null;

	@Override
	public List<CategoryModel> findAll() {
		String sql = "select * from categories ";
		List<CategoryModel> list_category = new ArrayList<>();
		try {
			conn = super.getConnection();
			ps = conn.prepareStatement(sql);
			rs = ps.executeQuery();
			while (rs.next()) {
				CategoryModel category = new CategoryModel();
				category.setCategoryid(rs.getInt("categoryid"));
				category.setCategoryname(rs.getString("categoryname"));
				category.setImages(rs.getString("images"));
				category.setStatus(rs.getInt("status"));
				list_category.add(category);
				
			}
			conn.close();
			ps.close();
			rs.close();
			return list_category;

		} catch (Exception ex) {
			ex.printStackTrace();
		}

		return null;
	}

	@Override
	public CategoryModel findById(int id) {
		String sql = "Select * from categories where categoryid = ? ";
		try {
			conn=super.getConnection();
			ps=conn.prepareStatement(sql);
			ps.setInt(1, id);
			rs=ps.executeQuery();
			CategoryModel category = new CategoryModel();
			while(rs.next()) {				
				category.setCategoryid(rs.getInt("categoryid"));
				category.setCategoryname(rs.getString("categoryname"));
				category.setImages(rs.getString("images"));
				category.setStatus(rs.getInt("status"));		
			}
			conn.close();
			ps.close();
			rs.close();
			return category;
		}catch(Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public void insert(CategoryModel category) {
		String sql = "Insert into categories (categoryname,images,status)  values (?,?,?)";
		try {
			conn=super.getConnection();
			ps=conn.prepareStatement(sql);
			ps.setString(1, category.getCategoryname() );
			ps.setString(2, category.getImages());
			ps.setInt(3, category.getStatus());
			ps.executeUpdate();
			ps.close();
			conn.close();
		}catch(Exception e) {
			e.printStackTrace();
		}
		
	}

	@Override
	public void update(CategoryModel category) {
		String sql = "UPDATE categories SET categoryname = ?, images = ?, status = ? WHERE categoryid = ?";
		try {
		    conn = super.getConnection();
		    ps = conn.prepareStatement(sql);
		    ps.setString(1, category.getCategoryname());
		    ps.setString(2, category.getImages());
		    ps.setInt(3, category.getStatus());
		    ps.setInt(4, category.getCategoryid());
		    ps.executeUpdate();
		    ps.close();
		    conn.close();
		} catch (Exception e) {
		    e.printStackTrace();
		}
		
	}

	@Override
	public void delete(int id) {
		String sql = "delete from categories where categoryid = ?";
		try {
			conn= super.getConnection();
			ps=conn.prepareStatement(sql);
			ps.setInt(1, id);
			ps.executeUpdate();
			ps.close();
			conn.close();
					
		}catch(Exception e ) {
			e.printStackTrace();
		}
		
	}

	@Override
	public List<CategoryModel> findName(String keyword) {
		String sql = "Select * from categories where categoryname like ? ";
		List<CategoryModel> list_cate = new ArrayList<>();
		try {
			conn=super.getConnection();
			ps=conn.prepareStatement(sql);
			ps.setString(1, keyword);
			rs= ps.executeQuery();
			while(rs.next()) {
				CategoryModel cate = new CategoryModel();
				cate.setCategoryid(rs.getInt("categoryid"));
				cate.setCategoryname(rs.getString("categoryname"));
				cate.setImages(rs.getString("images"));
				cate.setStatus(rs.getInt("status"));
				list_cate.add(cate);
			}
			conn.close();
			ps.close();
			rs.close();
			return list_cate;
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	public static void main(String[] args) {
		
	        
	    
		
			
	}

}
