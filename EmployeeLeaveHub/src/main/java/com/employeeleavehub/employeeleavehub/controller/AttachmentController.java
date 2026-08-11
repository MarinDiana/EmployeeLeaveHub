package com.employeeleavehub.employeeleavehub.controller;

import com.employeeleavehub.employeeleavehub.entity.Attachment;
import com.employeeleavehub.employeeleavehub.service.AttachmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/attachments")
@RequiredArgsConstructor
public class AttachmentController {
    private final AttachmentService attachmentService;
    @PostMapping(value = "/{leaveRequestId}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public Attachment uploadAttachment(
            @PathVariable Integer leaveRequestId,
            @RequestPart("file") MultipartFile file) {
        return attachmentService.uploadAttachment(leaveRequestId, file);
    }
}