package Controller;

import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import Model.User;

import Model.Post;
import Model.SeachDAO;


@WebServlet("/Seach") 
public class CSeach extends HttpServlet {
    private SeachDAO dao = new SeachDAO();

    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String keyword = request.getParameter("keyword");

        if (keyword != null && !keyword.trim().isEmpty()) {
            // TRƯỜNG HỢP 1: TÌM KIẾM
            List<User> list = dao.timKiem(keyword);
            request.setAttribute("ketQua", list);
            request.setAttribute("mode", "search"); // Đánh dấu để JSP biết đang hiện kết quả tìm kiếm
        } else {
            // TRƯỜNG HỢP 2: HIỆN NEWS FEED (TRANG CHỦ)
            // Giả sử ID của bạn đang là 1 (Thực tế lấy từ Session)
            int userId = 1; 
            List<Post> feed = dao.getNewsFeed(userId);
            request.setAttribute("listFeed", feed);
            request.setAttribute("mode", "feed"); // Đánh dấu để JSP hiện News Feed
        }

        request.getRequestDispatcher("Seach.jsp").forward(request, response);
    }
}