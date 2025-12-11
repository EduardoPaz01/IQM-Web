package servlet;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.HttpURLConnection;
import java.net.URL;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.json.JSONArray;
import org.json.JSONObject;

@WebServlet("/conQuestao")
public class conQuestionServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public conQuestionServlet() {
		super();
	}

	@Override protected void doGet(HttpServletRequest request,HttpServletResponse response) throws ServletException, IOException {
		// Conexão com o web service
		URL url = new URL("http://localhost/web-service/question/question_consult.php");
		HttpURLConnection conn = (HttpURLConnection) url.openConnection();
		conn.setRequestMethod("GET");
		conn.setRequestProperty("Accept", "application/json");
		
		// Lendo a resposta JSON
		InputStreamReader isr = new InputStreamReader(
		conn.getInputStream(), "UTF-8");
		BufferedReader in = new BufferedReader(isr);
		StringBuilder jsonBuilder = new StringBuilder();
		String line;
		while ((line = in.readLine()) != null) { jsonBuilder.append(line); }
		in.close();
		conn.disconnect();
		
		// Convertendo o JSON recebido para JSONArray
		JSONArray Array = new
		JSONArray(jsonBuilder.toString());
		//Setando o response para apresentar acentuação
		response.setCharacterEncoding("UTF-8");
		response.setContentType("text/html;charset=UTF-8");
		//Criando objeto para envio do html ao cliente
		PrintWriter pwHTML = response.getWriter();
		
		//Abrindo as TAGs do arquivo HTML
		pwHTML.println("<!DOCTYPE html>"); 	pwHTML.println("<html lang=\"pt-br\">");
		pwHTML.println("<head>"); pwHTML.println("<meta charset=\"UTF-8\">");
		pwHTML.println("<title>Question List</title>");
		//CSS do HTML
		pwHTML.println("<style>"); 
		pwHTML.println("table { border-collapse: collapse; width: 100%; }");
		pwHTML.println("th, td { border: 1px solid #ccc; padding: 8px;");
		pwHTML.println(" text-align: left; }");
		pwHTML.println("th { background-color: #f2f2f2; }");
		pwHTML.println("</style></head>");
		//Corpo do HTML
		pwHTML.println("<body><h2>Lista de Usuários</h2>");
		//Abrindo a TAG da Tabela de resultados
		pwHTML.println("<table>");
		//Definindo os titulo das colunas da tabela
		pwHTML.println("<tr>");
		pwHTML.println("<th>idQuestion</th>");
		pwHTML.println("<th>Question</th>");
		pwHTML.println("<th>Answer</th>");
		pwHTML.println("<th>Topic</th>");
		pwHTML.println("<th>Tip</th>");
		pwHTML.println("<th>Options</th>");
		pwHTML.println("<th>Black-list</th>");
		pwHTML.println("<th>Subject</th>");
		pwHTML.println("</tr>");
		
		//Gerando as linhas de dados da tabela de resultados
		for (int i = 0; i < Array.length(); i++) {
		JSONObject user = Array.getJSONObject(i);
			pwHTML.println("<tr>");
			pwHTML.println("<td>" + user.getInt("idquestion")+ "</td>");
			pwHTML.println("<td>" + user.getString("nStatement")+ "</td>");
			pwHTML.println("<td>" +	user.getString("nAnswer") + "</td>");
			pwHTML.println("<td>" + user.getString("nTopic") + "</td>");
			pwHTML.println("<td>" +	user.getString("nTip") + "</td>");
			pwHTML.println("<td>" + user.getString("nOptions") +	"</td>");
			pwHTML.println("<td>" + user.getString("nBlackliist") +	"</td>");
			pwHTML.println("<td>" +	user.getInt("idsubject") + "</td>");
			pwHTML.println("</tr>");
		}
		//Fechando a TAG da tabela de resultados
		pwHTML.println("</table>");
		//Fechando as TAGs do arquivo HTML
		pwHTML.println("</body></html>");
	}

}