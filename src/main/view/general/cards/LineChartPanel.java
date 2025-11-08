
package main.view.general.cards;

import org.knowm.xchart.*;
import org.knowm.xchart.style.Styler;

import javax.swing.*;
import java.awt.*;
import java.text.*;
import java.util.*;
import java.util.List;
import org.knowm.xchart.style.colors.XChartSeriesColors;
import org.knowm.xchart.style.lines.SeriesLines;
import org.knowm.xchart.style.markers.SeriesMarkers;

public class LineChartPanel extends javax.swing.JPanel {
    
    private XYChart chart;
    private XChartPanel<XYChart> chartPanel;
    
    public LineChartPanel() {
        initComponents();
        if (java.beans.Beans.isDesignTime()) {
            setLayout(new BorderLayout());
            JLabel placeholder = new JLabel("Line Chart Preview", SwingConstants.CENTER);
            placeholder.setForeground(Color.GRAY);
            placeholder.setBackground(Color.WHITE);
            placeholder.setFont(new Font("Roboto", Font.PLAIN, 14));
            add(placeholder, BorderLayout.CENTER);
            return;
        }
        
        List<Date> xData = new ArrayList<>();
        List<Double> yData = new ArrayList<>();
        
        DateFormat sdf = new SimpleDateFormat("dd.MM.yyyy");
        try {
            for (int i = 1; i <= 10; i++) {
                xData.add(sdf.parse(i + ".10.2008"));
                yData.add(Math.random() * i);
            }
        } catch (ParseException e) {
            e.printStackTrace();
        }

        Map<String, Map.Entry<List<Date>, List<Double>>> data = new LinkedHashMap<>();
        data.put("Fake Data", new AbstractMap.SimpleEntry<>(xData, yData));

        initChart(data, "Line Chart Overview");
    }
    
    private void initChart(Map<String, Map.Entry<List<Date>, List<Double>>> data, String title) {
        chart = new XYChartBuilder()
                .width(600)
                .height(400)
                .title(title)
                .xAxisTitle("Date")
                .yAxisTitle("Value")
                .build();

        // Chart styling
        chart.getStyler().setChartBackgroundColor(Color.WHITE);
        chart.getStyler().setPlotBackgroundColor(new Color(245, 245, 245));
        chart.getStyler().setLegendPosition(Styler.LegendPosition.InsideSE);
        chart.getStyler().setLegendFont(new Font(Font.SANS_SERIF, Font.PLAIN, 12));
        chart.getStyler().setChartTitleFont(new Font(Font.SANS_SERIF, Font.BOLD, 16));
        chart.getStyler().setAxisTitleFont(new Font(Font.SANS_SERIF, Font.ITALIC, 14));
        chart.getStyler().setAxisTickLabelsFont(new Font(Font.SANS_SERIF, Font.PLAIN, 12));
        chart.getStyler().setDatePattern("dd-MMM");
        chart.getStyler().setPlotGridLinesVisible(false);
        chart.getStyler().setDecimalPattern("#0.00");
        chart.getStyler().setPlotContentSize(0.9);

        // Add data series
        data.forEach((seriesName, entry) -> {
            XYSeries series = chart.addSeries(seriesName, entry.getKey(), entry.getValue());
            series.setLineColor(XChartSeriesColors.GREEN);
            series.setMarker(SeriesMarkers.CIRCLE);
            series.setLineStyle(SeriesLines.SOLID);
        });

        chartPanel = new XChartPanel<>(chart);
        setLayout(new BorderLayout());
        add(chartPanel, BorderLayout.CENTER);
    }

    public void updateData(Map<String, Map.Entry<List<Date>, List<Double>>> data, String title) {
        if (chart == null) return;

        chart.setTitle(title);
        chart.getSeriesMap().clear();

        data.forEach((seriesName, entry) -> {
            XYSeries series = chart.addSeries(seriesName, entry.getKey(), entry.getValue());
            series.setLineColor(XChartSeriesColors.GREEN);
            series.setMarker(SeriesMarkers.CIRCLE);
            series.setLineStyle(SeriesLines.SOLID);
        });

        chartPanel.revalidate();
        chartPanel.repaint();
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
