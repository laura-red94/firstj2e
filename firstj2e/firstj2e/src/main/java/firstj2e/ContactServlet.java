package firstj2e;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.IOException;
import java.io.PrintWriter;

//creer une route ou déployer une servlet par annotation
@WebServlet("/affiche")
public class ContactServlet extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) 
	throws ServletException, IOException {
		
		//récuperer les donnees du formulaire
		String prenom = request.getParameter("prenom");
		String nom = request.getParameter("nom");
		String mail = request.getParameter("mail");
		String tel = request.getParameter("tel");
		String message = request.getParameter("message");
		
		PrintWriter out = response.getWriter();
		out.println("<!DOCTYPE html><html><head><meta charset = 'utf-8'><title>Affichage contact</title></head><body>");
		out.println("<h2>Prenom : "+prenom+"<h2>");
		out.println("<h2>Nom : "+nom+"<h2>");
		out.println("<h2>Mail : "+mail+"<h2>");
		out.println("<h2>Telephone : "+tel+"<h2>");
		out.println("<h2>Message : "+message+"<h2>");
		out.println("</body></html>");
	}
}
