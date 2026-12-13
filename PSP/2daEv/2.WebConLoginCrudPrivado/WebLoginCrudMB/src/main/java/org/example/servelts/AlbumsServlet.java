package org.example.servelts;

import jakarta.inject.Inject;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.dao.imp.AlbumRepository;
import org.example.domain.model.Album;
import org.example.domain.service.AlbumService;
import org.example.listeners.ThymeLeafListener;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.WebContext;
import org.thymeleaf.web.IWebExchange;
import org.thymeleaf.web.servlet.JakartaServletWebApplication;
import java.io.IOException;
import java.util.List;

@WebServlet(name = "AlbumsServlet", value = "/priv/albums")
public class AlbumsServlet extends HttpServlet {
    private final AlbumService albumService;

    @Inject
    public AlbumsServlet() {
        this.albumService = new AlbumService(new AlbumRepository());
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        TemplateEngine templateEngine = (TemplateEngine) getServletContext().getAttribute(
                ThymeLeafListener.TEMPLATE_ENGINE_ATTR);
        IWebExchange webExchange = JakartaServletWebApplication.buildApplication(getServletContext())
                .buildExchange(req, resp);
        WebContext context = new WebContext(webExchange);

        String template = "albums";

        List<Album> albumList = albumService.getAll();

        context.setVariable("albums", albumList);
        templateEngine.process(template, context, resp.getWriter());
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        int id = Integer.parseInt(req.getParameter("id"));

        albumService.delete(id);
        resp.sendRedirect(req.getContextPath() + "/priv/albums");
    }
}
