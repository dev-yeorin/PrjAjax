package aptproduct;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Map;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@WebServlet("/product")
public class product extends HttpServlet {
	private static final long serialVersionUID = 1L;
       

	protected void doGet(HttpServletRequest request, 
						HttpServletResponse response) 
								throws ServletException, IOException {
		
		// http://localhost:8080/product?name=
		request.setCharacterEncoding("utf-8");
		String name = request.getParameter("name");
		
		Map<String, String> map = new HashMap<>();
		map.put("강호동", "JSP");
		map.put("유재석", "Node");
		map.put("신동엽", "Java");
		map.put("서장훈", "Spring");
		map.put("아이유", "Jquery");
		
		// String 	   name = "강호동";
		String language = map.get(name);
		
		// 출력
		response.setContentType("text/html;charset=utf-8");
		response.setContentType("application/json;charset=utf-8");
		PrintWriter out  = response.getWriter();
		
		String		json  = """
					{
					"name"		: "%s",
					"language"	: "%s"
					}
					""".formatted(name, language); // jdk 17
		
	    out.print(json);
		out.flush();
		out.close();

	}


	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
