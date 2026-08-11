package com.employeeleavehub.employeeleavehub.service;

import com.employeeleavehub.employeeleavehub.repository.LeaveRequestRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.employeeleavehub.employeeleavehub.entity.LeaveRequest;
import org.openpdf.text.Document;
import java.io.ByteArrayOutputStream;
import org.openpdf.text.pdf.PdfWriter;
import org.openpdf.text.Paragraph;

@Service
@RequiredArgsConstructor
public class PdfServiceImpl implements PdfService {
    private final LeaveRequestRepository leaveRequestRepository;
    @Override
    public byte[] generateLeaveRequestPdf(Integer leaveRequestId) {
        LeaveRequest leaveRequest = leaveRequestRepository.findById(leaveRequestId)
                .orElseThrow(() -> new RuntimeException("Leave request not found"));
        Document document = new Document();
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        PdfWriter.getInstance(document, outputStream);
        document.open();
        document.add(new Paragraph("Leave Request #" + leaveRequest.getLeaveRequestId()));
        document.add(new Paragraph("Employee: " + leaveRequest.getEmployee().getName()));
        document.add(new Paragraph("Leave type: " + leaveRequest.getLeaveType().getName()));
        document.add(new Paragraph("Period: " + leaveRequest.getStartDate() + " - " + leaveRequest.getEndDate()));
        document.add(new Paragraph("Status: " + leaveRequest.getStatus()));
        document.add(new Paragraph("Working days: " + leaveRequest.getWorkingDays()));
        document.add(new Paragraph("Comment: " + leaveRequest.getComment()));
        document.add(new Paragraph("Attachment: " + leaveRequest.getAttachmentPath()));
        document.close();
        return outputStream.toByteArray();
    }
}