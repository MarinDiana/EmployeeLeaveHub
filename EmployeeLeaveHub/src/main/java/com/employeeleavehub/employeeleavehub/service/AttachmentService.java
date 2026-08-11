package com.employeeleavehub.employeeleavehub.service;

import com.employeeleavehub.employeeleavehub.entity.Attachment;
import org.springframework.web.multipart.MultipartFile;

public interface AttachmentService {
    Attachment uploadAttachment(Integer leaveRequestId, MultipartFile file);
}