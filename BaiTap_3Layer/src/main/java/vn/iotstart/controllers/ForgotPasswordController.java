package vn.iotstart.controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import vn.iotstart.impl.UserServiceImpl;
import vn.iotstart.models.UserModel;

import java.io.IOException;

/**
 * Servlet implementation class ForgotPasswordController
 */
@WebServlet(urlPatterns = {"/forgotpassword"})
public class ForgotPasswordController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ForgotPasswordController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.getRequestDispatcher("/views/forgotpassword.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String username = req.getParameter("usn");
		String email = req.getParameter("email");
		String fullname = req.getParameter("fname");
		String phone = req.getParameter("phone");
		String newpassword = req.getParameter("newpassword");
		UserServiceImpl user_service = new UserServiceImpl();
		UserModel user = user_service.getbyusername(username);
		String alertMsg ="";
		
		 if(user.getEmail().equals(email)&&user.getFullname().equals(fullname)&&user.getPhone().equals(phone)) {
			user_service.resetPassword(username, newpassword);
			alertMsg="Reset password thanh cong! Vui long quay tro lai trang dang nhap ";
			req.setAttribute("alert", alertMsg);
			req.getRequestDispatcher("/views/forgotpassword.jsp").forward(req, resp);	
		}
		 else {
				alertMsg = "Sai thong tin xac thuc! Vui long kiem tra lai";
				req.setAttribute("alert", alertMsg);
				req.getRequestDispatcher("/views/forgotpassword.jsp").forward(req, resp);;
				
			}
		
		
	}

}
