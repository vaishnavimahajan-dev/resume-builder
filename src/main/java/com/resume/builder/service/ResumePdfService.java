package com.resume.builder.service;

import com.lowagie.text.*;
import com.lowagie.text.pdf.PdfWriter;
import com.lowagie.text.pdf.draw.LineSeparator;
import com.resume.builder.entity.Resume;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;

@Service
public class ResumePdfService {

    private static final Font NORMAL =
            FontFactory.getFont(FontFactory.TIMES_ROMAN, 12, Font.NORMAL);

    private static final Font HEADING =
            FontFactory.getFont(FontFactory.TIMES_ROMAN, 14, Font.BOLD);

    private static final Font NAME =
            FontFactory.getFont(FontFactory.TIMES_ROMAN, 18, Font.BOLD);

    public byte[] generatePdf(Resume r) {

        try {
            ByteArrayOutputStream out = new ByteArrayOutputStream();

            Document document = new Document(PageSize.A4, 40, 40, 40, 40);
            PdfWriter.getInstance(document, out);
            document.open();

            /* ===== NAME ===== */
            Paragraph name = new Paragraph(r.getName(), NAME);
            name.setAlignment(Element.ALIGN_CENTER);
            document.add(name);

            /* ===== CONTACT ===== */
            Paragraph contact = new Paragraph(
                    r.getAddress() + " | " +
                            r.getEmail() + " | " +
                            r.getLinkedin() + " | " +
                            r.getMobile() + "\n" +
                            r.getGithub(),
                    NORMAL
            );
            contact.setAlignment(Element.ALIGN_CENTER);
            contact.setSpacingAfter(10);
            document.add(contact);

            addLine(document);

            /* ===== SUMMARY ===== */
            addHeading(document, "PROFILE SUMMARY");
            addParagraph(document, r.getSummary());
            addLine(document);

            /* ===== EDUCATION ===== */
            addHeading(document, "EDUCATION");
            addParagraph(document, r.getEducation());
            addLine(document);

            /* ===== SKILLS ===== */
            addHeading(document, "TECHNICAL SKILLS");
            addParagraph(document, r.getSkills());
            addLine(document);

            /* ===== EXPERIENCE ===== */
            addHeading(document, "PROFESSIONAL EXPERIENCE");
            addParagraph(document, r.getExperience());
            addLine(document);

            /* ===== ACHIEVEMENTS ===== */
            addHeading(document, "ACHIEVEMENTS");
            addBulletParagraph(document, r.getAchievements());

            document.close();
            return out.toByteArray();

        } catch (Exception e) {
            throw new RuntimeException("PDF generation failed", e);
        }
    }

    /* ================= HELPERS ================= */

    private void addHeading(Document doc, String text) throws DocumentException {
        Paragraph p = new Paragraph(text, HEADING);
        p.setSpacingBefore(10);
        p.setSpacingAfter(5);
        doc.add(p);
    }

    private void addParagraph(Document doc, String text) throws DocumentException {
        if (text == null) return;
        for (String line : text.split("<br>|\\n")) {
            if (line.trim().isEmpty()) continue;
            doc.add(new Paragraph(line.trim(), NORMAL));
        }
    }

    // ✅ FIXED HERE: skip empty lines
    private void addBulletParagraph(Document doc, String text) throws DocumentException {
        if (text == null) return;
        for (String line : text.split("<br>|\\n")) {
            if (line.trim().isEmpty()) continue; // ⭐ THIS LINE FIXES EXTRA BULLETS
            Paragraph p = new Paragraph("• " + line.trim(), NORMAL);
            p.setIndentationLeft(15);
            doc.add(p);
        }
    }

    private void addLine(Document doc) throws DocumentException {
        LineSeparator ls = new LineSeparator();
        ls.setLineWidth(1);
        doc.add(new Chunk(ls));
    }
}
