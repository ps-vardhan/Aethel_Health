package com.aethelhealth.ui;

import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.Route;

@Route("")
public class WelcomeView extends VerticalLayout {

    public WelcomeView() {
        // Layout styling
        setSizeFull();
        setAlignItems(Alignment.CENTER);
        setJustifyContentMode(JustifyContentMode.CENTER);

        H1 title = new H1("Welcome to Aethal Health");
        Paragraph subtitle = new Paragraph("Intelligent CBC Checkup Processing System");
        
        Button startButton = new Button("Start New Checkup");
        startButton.addThemeVariants(ButtonVariant.LUMO_PRIMARY, ButtonVariant.LUMO_LARGE);
        
        // Navigate to the form page when clicked
        startButton.addClickListener(e -> UI.getCurrent().navigate(CheckupFormView.class));

        add(title, subtitle, startButton);
    }
}
