package com.employeeleavehub.employeeleavehub.repository;

import com.employeeleavehub.employeeleavehub.entity.Attachment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AttachmentRepository extends JpaRepository<Attachment, Integer> {

}