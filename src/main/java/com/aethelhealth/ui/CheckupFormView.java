package com.aethelhealth.ui;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.NumberField;
import com.vaadin.flow.component.upload.Upload;
import com.vaadin.flow.component.upload.receivers.MemoryBuffer;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.router.PageTitle;

@Route("form")
@PageTitle("CBC Checkup Entry | Aethal Health")
public class CheckupFormView extends VerticalLayout {

    public CheckupFormView() {
        setAlignItems(Alignment.CENTER);
        
        H2 header = new H2("CBC Checkup Entry");

        // --- OCR Input Section ---
        MemoryBuffer buffer = new MemoryBuffer();
        Upload upload = new Upload(buffer);
        upload.setAcceptedFileTypes("image/jpeg", "image/png", "application/pdf");
        
        // Setup upload button with camera/file icon
        Button uploadButton = new Button("Upload Report or Take Photo");
        uploadButton.setIcon(new Icon(VaadinIcon.CAMERA));
        upload.setUploadButton(uploadButton);
        upload.setDropLabel(new Span("Drop file here or click to upload"));

        HorizontalLayout ocrSection = new HorizontalLayout(upload);
        ocrSection.setPadding(true);
        ocrSection.setAlignItems(Alignment.CENTER);

        // --- Form Fields Section ---
        FormLayout formLayout = new FormLayout();
        // Make the form responsive: 1 column on mobile, 3 columns on desktop
        formLayout.setResponsiveSteps(
                new FormLayout.ResponsiveStep("0", 1),
                new FormLayout.ResponsiveStep("500px", 2),
                new FormLayout.ResponsiveStep("800px", 3)
        );

        // 12 Canonical CBC Fields
        NumberField wbc = new NumberField("WBC");
        NumberField rbc = new NumberField("RBC");
        NumberField hemoglobin = new NumberField("Hemoglobin");
        NumberField hematocrit = new NumberField("Hematocrit");
        NumberField mcv = new NumberField("MCV");
        NumberField mch = new NumberField("MCH");
        NumberField mchc = new NumberField("MCHC");
        NumberField rdw = new NumberField("RDW");
        NumberField platelet = new NumberField("Platelet");
        NumberField mpv = new NumberField("MPV");
        NumberField neutrophil = new NumberField("Neutrophil %");
        NumberField lymphocyte = new NumberField("Lymphocyte %");

        formLayout.add(wbc, rbc, hemoglobin, hematocrit, mcv, mch, 
                       mchc, rdw, platelet, mpv, neutrophil, lymphocyte);

        formLayout.setMaxWidth("1000px");

        // Submit Button
        Button submitButton = new Button("Submit Checkup Data");
        submitButton.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
        submitButton.getStyle().set("margin-top", "20px");

        add(header, ocrSection, formLayout, submitButton);
    }
}
