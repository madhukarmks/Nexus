package com.nexushr.app.support;

import com.lowagie.text.Document;
import com.lowagie.text.Paragraph;
import com.lowagie.text.pdf.PdfWriter;
import com.nexushr.domain.model.PayrollRecord;
import java.io.ByteArrayOutputStream;
import org.springframework.stereotype.Component;

@Component
public class PayslipPdfGenerator {

    public byte[] generate(PayrollRecord payroll) {
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        Document document = new Document();
        PdfWriter.getInstance(document, outputStream);
        document.open();
        document.add(new Paragraph("NexusHR Payslip"));
        document.add(new Paragraph("Employee: " + payroll.getEmployee().getFirstName() + " " + payroll.getEmployee().getLastName()));
        document.add(new Paragraph("Month: " + payroll.getPayrollMonth()));
        document.add(new Paragraph("Gross Pay: " + payroll.getGrossPay()));
        document.add(new Paragraph("Tax Deduction: " + payroll.getTaxDeduction()));
        document.add(new Paragraph("Net Pay: " + payroll.getNetPay()));
        document.close();
        return outputStream.toByteArray();
    }
}

