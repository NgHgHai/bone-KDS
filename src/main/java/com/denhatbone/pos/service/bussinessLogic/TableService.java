package com.denhatbone.pos.service.bussinessLogic;

import com.denhatbone.pos.entity.SessionEntity;
import com.denhatbone.pos.entity.TableEntity;
import com.denhatbone.pos.repository.SessionRepo;
import com.denhatbone.pos.repository.TableRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class TableService {
    private final TableRepo tableRepo;
    private final SessionRepo sessionRepo;

    @Transactional
    public SessionEntity openTable(Long tableId) {

        TableEntity table = tableRepo.findById(tableId)
                .orElseThrow(() -> new RuntimeException("Table not found"));

        if (!table.getStatus().equals("AVAILABLE")) {
            throw new RuntimeException("Table is not available");
        }

        table.setStatus("OCCUPIED");

        SessionEntity session = new SessionEntity();
        session.setTable(table);
        session.setStatus("ACTIVE");

        return sessionRepo.save(session);
    }
}
