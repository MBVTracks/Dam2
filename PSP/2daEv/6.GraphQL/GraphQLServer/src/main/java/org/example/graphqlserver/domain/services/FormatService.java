package org.example.graphqlserver.domain.services;

import org.example.graphqlserver.common.utils.Constants;
import org.example.graphqlserver.dao.repositories.imp.FormatRepository;
import org.example.graphqlserver.domain.model.Format;
import org.example.graphqlserver.errors.FilledFieldsException;
import org.example.graphqlserver.errors.NotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class FormatService {
    private final FormatRepository formatRepository;

    public FormatService(FormatRepository formatRepository) {
        this.formatRepository = formatRepository;
    }

    @Transactional
    public Format getFormatByAlbumId(int id) {
        Format format = formatRepository.getFormatByAlbumId(id);

        if (format == null)
            throw new NotFoundException(Constants.FORMAT_NOT_FOUND);

        return format;
    }

    @Transactional
    public Format updateFormat(Format format) {
        if (format.getType() == null || format.getType().isBlank() ||
        format.getEdition() == null || format.getEdition().isBlank() ||
        format.getReleaseDate() == null)
            throw new FilledFieldsException(Constants.FIELDS_REQUIRED);

        return formatRepository.updateFormat(format);
    }
}
