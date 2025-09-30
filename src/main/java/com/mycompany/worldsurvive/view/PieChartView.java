package com.mycompany.worldsurvive.view;

import java.awt.Color;
import java.awt.Font;
import java.util.Map;
import javax.swing.JFrame;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.PiePlot;
import org.jfree.data.general.DefaultPieDataset;

public class PieChartView extends JFrame {

    private final Color primaryColor = Color.decode("#2c3e50");   
    private final Color backgroundColor = Color.decode("#ecf0f1"); 
    private final Font titleFont = new Font("Segoe UI", Font.BOLD, 18);
    private final Font labelFont = new Font("Segoe UI", Font.PLAIN, 12);

    public PieChartView(String title, Map<String, Integer> data) {
        super(title);

        DefaultPieDataset dataset = new DefaultPieDataset();
        for (Map.Entry<String, Integer> entry : data.entrySet()) {
            dataset.setValue(entry.getKey(), entry.getValue());
        }

        JFreeChart chart = ChartFactory.createPieChart(
            title,          
            dataset,         
            true,           
            true,           
            false);          

        chart.setBackgroundPaint(backgroundColor);

        chart.getTitle().setFont(titleFont);
        chart.getTitle().setPaint(primaryColor);

        PiePlot plot = (PiePlot) chart.getPlot();
        plot.setBackgroundPaint(null);  
        plot.setLabelFont(labelFont);
        plot.setLabelBackgroundPaint(new Color(255, 255, 255, 180)); 
        plot.setOutlinePaint(backgroundColor); 
        plot.setShadowPaint(null); 

        chart.getLegend().setBackgroundPaint(backgroundColor);
        chart.getLegend().setItemFont(labelFont);
        chart.getLegend().setItemPaint(primaryColor);
        chart.getLegend().setBorder(0, 0, 0, 0); 

        ChartPanel chartPanel = new ChartPanel(chart);
        chartPanel.setBorder(null);
        setContentPane(chartPanel);

        
        setSize(800, 600);
        setLocationRelativeTo(null); 
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); 
    }
}