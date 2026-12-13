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

@WebServlet(name = "EditAlbumServlet", value = "/priv/edit_album")
public class EditAlbumServlet extends HttpServlet {

    private final AlbumService albumService;

    @Inject
    public EditAlbumServlet() {
        this.albumService = new AlbumService(new AlbumRepository());
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        TemplateEngine templateEngine = (TemplateEngine) getServletContext().getAttribute(
                ThymeLeafListener.TEMPLATE_ENGINE_ATTR);
        IWebExchange webExchange = JakartaServletWebApplication.buildApplication(getServletContext())
                .buildExchange(req, resp);
        WebContext context = new WebContext(webExchange);

        String template = "editAlbum";

        int id = Integer.parseInt(req.getParameter("id"));
        Album album = albumService.getAlbumById(id);

        context.setVariable("album", album);
        templateEngine.process(template, context, resp.getWriter());
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        int id = Integer.parseInt(req.getParameter("id"));
        String name = req.getParameter("name");
        String gender = req.getParameter("gender");
        double price = Double.parseDouble(req.getParameter("price"));

        Album album = new Album(name, gender, price);
        album.setId(id);

        albumService.update(album);
        resp.sendRedirect(req.getContextPath() + "/priv/albums");
    }
}

