package org.example.graphqlserver.dao.repositories;

import org.example.graphqlserver.domain.model.Format;

public interface FormatDao {
    Format getFormatByAlbumId(int id);
    Format updateFormat(Format format);
}
