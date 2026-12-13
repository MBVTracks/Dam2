package org.example.ui;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/resultado")
public class MiPrimerServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.sendRedirect("index.html");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //Primero se comprueba los datos de la sesión.
        Integer randomNum = (Integer) req.getSession().getAttribute("numRandom");
        Integer intentos = (Integer) req.getSession().getAttribute("intentos");

        //Si los datos son nulos (primera vez), se inicializan.
        if (intentos == null || randomNum == null) {
            intentos = 0;
            randomNum = (int) (Math.random()*100);

            req.getSession().setAttribute("intentos", intentos);
            req.getSession().setAttribute("numRandom", randomNum);
        }

        intentos += 1;
        req.getSession().setAttribute("intentos", intentos);

        //Se recupera el numero introducido de la etiqueta input del HTML.
        String numeroIntroducido = req.getParameter("fnumber");
        int numIntroducidoInt = Integer.parseInt(numeroIntroducido);

        //Se compara.
        if (numIntroducidoInt == randomNum) {
            resp.getWriter().println("""
                    <html>
                    <body>
                    <h1>Enhorabuena!</h1>
                    <h2>el numero es:""" + randomNum + """
                    </h2>
                    <a href="index.html">Volver</a>
                    </body>
                    </html>"""
                    );

            intentos = 0;
            randomNum = 0;
            req.getSession().setAttribute("intentos", intentos);
            req.getSession().setAttribute("numRandom", randomNum);
        } else
            resp.getWriter().println("""
                    <html>
                    <body>
                    <h2> Fallaste, sigue intentandolo. Tu numero de intentos es:""" + intentos + """
                    </h2>
                    <a href="index.html">Volver</a>
                    </body>
                    </html>
                    """
            );
    }
}
