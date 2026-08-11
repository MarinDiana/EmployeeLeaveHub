package com.employeeleavehub.employeeleavehub.service;

public interface PdfService {
    byte[] generateLeaveRequestPdf(Integer leaveRequestId);
}