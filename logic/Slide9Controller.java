package logic;

import javafx.fxml.FXML;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Label;

public class Slide9Controller {

    @FXML
    private LineChart<Number, Number> lineChart;

    @FXML
    private NumberAxis xAxis;

    @FXML
    private NumberAxis yAxis;

    @FXML
    private Label formulaLabel;

    @FXML
    public void initialize() {
        showQuadratic();
    }

    @FXML
    private void showQuadratic() {
        xAxis.setLowerBound(-10);
        xAxis.setUpperBound(10);
        xAxis.setTickUnit(2);
        yAxis.setLowerBound(-10);
        yAxis.setUpperBound(100);
        yAxis.setTickUnit(10);
        formulaLabel.setText("Текущая функция: y = x²");
        plotFunction("y = x²", x -> x * x, -10, 10, 0.25);
    }

    @FXML
    private void showSine() {
        xAxis.setLowerBound(-10);
        xAxis.setUpperBound(10);
        xAxis.setTickUnit(2);
        yAxis.setLowerBound(-1.5);
        yAxis.setUpperBound(1.5);
        yAxis.setTickUnit(0.5);
        formulaLabel.setText("Текущая функция: y = sin(x)");
        plotFunction("y = sin(x)", Math::sin, -10, 10, 0.1);
    }

    @FXML
    private void showCosine() {
        xAxis.setLowerBound(-10);
        xAxis.setUpperBound(10);
        xAxis.setTickUnit(2);
        yAxis.setLowerBound(-1.5);
        yAxis.setUpperBound(1.5);
        yAxis.setTickUnit(0.5);
        formulaLabel.setText("Текущая функция: y = cos(x)");
        plotFunction("y = cos(x)", Math::cos, -10, 10, 0.1);
    }

    private void plotFunction(String seriesName, FunctionEvaluator evaluator, double start, double end, double step) {
        XYChart.Series<Number, Number> series = new XYChart.Series<>();
        series.setName(seriesName);

        for (double x = start; x <= end; x += step) {
            series.getData().add(new XYChart.Data<>(x, evaluator.apply(x)));
        }

        lineChart.getData().clear();
        lineChart.getData().add(series);
    }

    @FunctionalInterface
    private interface FunctionEvaluator {
        double apply(double x);
    }
}
