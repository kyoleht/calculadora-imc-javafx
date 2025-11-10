package com.example;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage palco) {

        Label titulo = new Label("Calculadora de IMC");
        titulo.getStyleClass().add("titulo");
        Label label1 = new Label("Digite seu peso: ");
        TextField campo_peso = new TextField();
        campo_peso.setPromptText("Peso, em KG");
        Label label2 = new Label("Digite sua altura: ");
        TextField campo_altura = new TextField();
        campo_altura.setPromptText("Altura, em CM");
        Label resultadoIMC = new Label();
        Label relatorioIMC = new Label();
        
        Button calcular = new Button("Calcular IMC");
        calcular.setOnAction(e -> {
            try { 
                double parse1 = Double.parseDouble(campo_peso.getText().replace(',', '.'));
                double parse2 = Double.parseDouble(campo_altura.getText().replace(',', '.'));
                
                calculoIMC calc1 = new calculoIMC();
                double resultado = calc1.calcular(parse1, parse2);
                
                relatorio relatorio1 = new relatorio();
                String relatorioString = relatorio1.exibirIMC(resultado);

                resultadoIMC.getStyleClass().add("resultado");

                resultadoIMC.setText(String.format("Seu IMC é: %.2f", resultado));
                relatorioIMC.setText("Relatório: " + relatorioString);
            } catch (NumberFormatException ex) {
                resultadoIMC.setText("Por favor, insira números válidos para peso e altura;");
            }
        });
        
        VBox layout = new VBox(10, titulo, label1, campo_peso, label2, campo_altura, calcular, resultadoIMC, relatorioIMC);

        layout.setPadding(new Insets(10));
        layout.setAlignment(Pos.CENTER);    
        
        Scene cena = new Scene(layout, 350, 250);
        
        cena.getStylesheets().add(getClass().getResource("style.css").toExternalForm());

        palco.setTitle("Calculadora de IMC");
        palco.setScene(cena);
        palco.show();
    }
    
    class calculoIMC {
        double calcular(double campo_peso, double campo_altura) {
            double altura;

            if (campo_altura < 10) {
                altura = campo_altura;
            } else {
                altura = campo_altura / 100;
            }

            return campo_peso / (altura * altura);
        }
    }

    class relatorio {
            String exibirIMC(double imc) {
                if (imc < 17) return "Muito abaixo do peso";
                    
                else if (imc > 17 && imc <= 18.49) return "Abaixo do peso";
                    
                else if (imc > 18.49 && imc <= 24.99) return "Peso normal";
                
                else if (imc > 25 && imc <= 29.99) return "Acima do peso";
                   
                else if (imc > 30 && imc <= 34.99) return "Obesidade I";
                    
                else if (imc > 35 && imc <= 39.99) return "Obesidade II";
                    
                else if (imc >= 40) return "Obesidade III";
                    
                else return "Erro ao calcular IMC";
            }
        }

    public static void main(String[] args) {
        launch(args);
    }
}

// adicionar estilo com css para melhorar a aparência

