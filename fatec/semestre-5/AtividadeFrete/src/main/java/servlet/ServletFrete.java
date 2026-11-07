package servlet;
import business.Frete;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Servlet implementation class ServletFrete
 */
@WebServlet("/ServletFrete")
public class ServletFrete extends HttpServlet {
	/*Autor: Bruno Wai Lu*/
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ServletFrete() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.getRequestDispatcher("index.jsp").forward(request, response); 
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		float peso, distancia;
		String modalidade;
		peso = Float.parseFloat(request.getParameter("txtPeso"));
		distancia = Float.parseFloat(request.getParameter("txtDistancia"));
		modalidade = request.getParameter("modalidade");
		
		Frete frete = new Frete(peso, distancia, modalidade);
		request.setAttribute("peso", frete.getPeso());
		request.setAttribute("distancia", frete.getDistancia());
		request.setAttribute("modalidade", frete.getModalidade());
		request.setAttribute("custo", frete.getCusto());
		
		RequestDispatcher dispatcher = request.getRequestDispatcher("/resultado.jsp");
		dispatcher.forward(request, response);
	}

}
