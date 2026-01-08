package com.example.szunetnapok;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.Spinner;

import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URL;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ResourceBundle;
import java.util.zip.InflaterInputStream;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;

import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;

public class HelloController implements Initializable {
    @FXML
    public Spinner<Integer> spinner_year;
    @FXML
    private Label welcomeText;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle){
        SpinnerValueFactory.IntegerSpinnerValueFactory integerSpinnerValueFactory = new SpinnerValueFactory.IntegerSpinnerValueFactory(2025, 2030);
        spinner_year.setValueFactory(integerSpinnerValueFactory);
        spinner_year.getValueFactory().setValue(2026);
    }

    @FXML
    protected void onShowButtonClick() throws IOException, InterruptedException, ParserConfigurationException, SAXException {
        YearHolidays yearHolidays = SzunetNapokApiClient.getYear(spinner_year.getValue());
    }
}