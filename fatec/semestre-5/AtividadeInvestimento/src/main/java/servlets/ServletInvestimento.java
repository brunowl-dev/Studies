package servlets;
/* ALUNOS: BRUNO WAI LU E MARCELO AZEVEDO*/
import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import business.Investimento;
/**
 * Servlet implementation class InvestimentoServlet
 */
@WebServlet("/ServletInvestimento")
public class ServletInvestimento extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ServletInvestimento() {
        super();
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.getRequestDispatcher("index.html").forward(request, response); 
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		float capital = Float.parseFloat(request.getParameter("txtCapital"));
		int tempo = Integer.parseInt(request.getParameter("txtTempo"));
		String tipo = request.getParameter("investimento");
		Investimento investimento = new Investimento(capital, tempo, tipo);
		float montante = investimento.getMontante();
		
		response.setContentType("text/html; charset=UTF-8");
	    try (PrintWriter out = response.getWriter()) {
	        out.println("""
	            <!DOCTYPE html>
	            <html lang="pt-br">
	            <head>
	                <meta charset="UTF-8">
	                <title>Resultado</title>
	            </head>
	            <body>
	                <h1>Resultado do investimento</h1>
	                <p>Valor inicial: R$ %.2f</p>
	                <p>Tipo de investimento: %s</p>
	                <p>Período: %d meses</p>
	                <p>Valor final: R$ %.2f</p>
	                <a href="ServletInvestimento">Voltar</a>
	            </body>
	            </html>
	            """.formatted(capital, tipo, tempo, montante));
	    }
	}
}

