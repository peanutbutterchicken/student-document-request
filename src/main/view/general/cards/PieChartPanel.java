    
package main.view.general.cards;

import org.knowm.xchart.PieChart;
import org.knowm.xchart.PieChartBuilder;
import org.knowm.xchart.XChartPanel;

import javax.swing.*;
import java.awt.*;
import java.util.LinkedHashMap;
import java.util.Map;


public class PieChartPanel extends javax.swing.JPanel {
    
    private PieChart chart;
    private XChartPanel<PieChart> chartPanel;
    
    public PieChartPanel(){
        initComponents();
        
        if (java.beans.Beans.isDesignTime()) {
            setLayout(new BorderLayout());
            JLabel placeholder = new JLabel("Pie Chart Preview", SwingConstants.CENTER);
            placeholder.setForeground(Color.GRAY);
            placeholder.setBackground(Color.WHITE);
            placeholder.setBackground(new Color(255,255,255));
            placeholder.setFont(new Font("Roboto", Font.PLAIN, 14));
            add(placeholder, BorderLayout.CENTER);
            return;
        }
        Map<String, Integer> placeholder = new LinkedHashMap<>();
        placeholder.put("Pending", 10);
        placeholder.put("Approved", 20);
        placeholder.put("Released", 30);
        placeholder.put("Completed", 40);

        initChart(placeholder, "Select a date range");
        
    }
    
    private void initChart(Map<String, Integer> data, String title) {
        chart = new PieChartBuilder()
                .width(400)
                .height(300)
                .title(title)
                .build();

        chart.getStyler().setLegendVisible(true);
        chart.getStyler().setPlotContentSize(0.9);
        chart.getStyler().setCircular(true);
        chart.getStyler().setSeriesColors(new Color[]{
                new Color(52, 152, 219),   // blue
                new Color(46, 204, 113),   // green
                new Color(241, 196, 15),   // yellow
                new Color(231, 76, 60),    // red
                new Color(155, 89, 182)    // purple
        });

        data.forEach(chart::addSeries);

        chartPanel = new XChartPanel<>(chart);
        setLayout(new BorderLayout());
        add(chartPanel, BorderLayout.CENTER);
    }
        
    public void updateData(Map<String, Integer> data, String title) {
        if (chart == null) return;

        chart.setTitle(title);
        chart.getSeriesMap().clear();
        data.forEach(chart::addSeries);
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
