package org.example.graphqlserver.ui.controllers;

import org.example.graphqlserver.domain.model.Format;
import org.example.graphqlserver.domain.services.FormatService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.graphql.data.method.annotation.SchemaMapping;
import org.springframework.stereotype.Controller;

@Controller
public class FormatController {
    private final FormatService formatService;

    public FormatController(FormatService formatService) {
        this.formatService = formatService;
    }

    @QueryMapping
    public Format getFormatByAlbumId(@Argument int id) {
        return formatService.getFormatByAlbumId(id);
    }

    @MutationMapping
    public Format updateFormat(@Argument Format format) {
        return formatService.updateFormat(format);
    }

}
