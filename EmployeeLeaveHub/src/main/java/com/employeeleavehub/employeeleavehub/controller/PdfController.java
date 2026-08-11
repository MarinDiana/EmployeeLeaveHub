package com.employeeleavehub.employeeleavehub.controller;
import com.employeeleavehub.employeeleavehub.service.PdfService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("/api/pdf")
@RequiredArgsConstructor
public class PdfController {
    private final PdfService pdfService;
    @GetMapping("/{leaveRequestId}")
    public byte[] generateLeaveRequestPdf(
            @PathVariable Integer leaveRequestId) {
        return pdfService.generateLeaveRequestPdf(leaveRequestId);
    }
}