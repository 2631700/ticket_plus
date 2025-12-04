package com.jspiders.dao;

import com.jspiders.entity.AuditroiumEntity;

public interface AuditoriumDao {
    void addAuditorium(AuditroiumEntity auditroiumEntity);
    void getAuditorium();
    void updateAuditorium();
    void deleteAuditorium();
}
