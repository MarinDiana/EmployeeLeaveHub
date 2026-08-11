package com.employeeleavehub.employeeleavehub.service;

import com.employeeleavehub.employeeleavehub.repository.LeaveRequestRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import com.employeeleavehub.employeeleavehub.entity.LeaveRequest;
import com.employeeleavehub.employeeleavehub.repository.AttachmentRepository;
import com.employeeleavehub.employeeleavehub.entity.Attachment;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class AttachmentServiceImpl implements AttachmentService {
    private final LeaveRequestRepository leaveRequestRepository;
    private final AttachmentRepository attachmentRepository;
    @Override
    public Attachment uploadAttachment(Integer leaveRequestId, MultipartFile file) {
        LeaveRequest leaveRequest = leaveRequestRepository.findById(leaveRequestId)
                .orElseThrow(() -> new RuntimeException("Leave request not found"));
        Attachment attachment = new Attachment();
        attachment.setLeaveRequest(leaveRequest);
        attachment.setFileName(file.getOriginalFilename());
        attachment.setFilePath(file.getOriginalFilename());
        attachment.setUploadedAt(LocalDateTime.now());
        attachmentRepository.save(attachment);
        leaveRequest.setAttachmentPath(file.getOriginalFilename());
        leaveRequestRepository.save(leaveRequest);
        return attachment;
    }
}