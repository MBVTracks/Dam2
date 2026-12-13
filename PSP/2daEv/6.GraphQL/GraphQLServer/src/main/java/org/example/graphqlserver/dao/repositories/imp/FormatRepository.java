package org.example.graphqlserver.dao.repositories.imp;

import jakarta.persistence.EntityManager;
import lombok.extern.log4j.Log4j2;
import org.example.graphqlserver.common.utils.Constants;
import org.example.graphqlserver.common.utils.JPAQueries;
import org.example.graphqlserver.dao.repositories.FormatDao;
import org.example.graphqlserver.domain.model.Format;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

@Log4j2
@Component
@Repository
public class FormatRepository implements FormatDao {
    private final EntityManager entityManager;

    public FormatRepository(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    @Override
    public Format getFormatByAlbumId(int id) {
        return entityManager.createQuery(JPAQueries.GET_FORMAT_BY_ALBUM_ID, Format.class)
                .setParameter(Constants.ID, id)
                .getSingleResultOrNull();
    }

    @Override
    public Format updateFormat(Format format) {
        return entityManager.merge(format);
    }
}
