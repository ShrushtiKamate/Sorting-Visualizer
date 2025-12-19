package sortingVisualizer;

import javax.swing.*;
import java.awt.*;

public class VisualizationPanel extends JPanel {
    private int[] array;
    private int[] highlightIndices = new int[]{-1, -1, -1}; // For highlighting comparing elements
    private Color[] highlightColors = {Color.RED, Color.BLUE, Color.GREEN};
    
    public VisualizationPanel() {
        setPreferredSize(new Dimension(1200, 500));
        setBackground(Color.BLACK);
    }
    
    public void setArray(int[] array) {
        this.array = array.clone();
        repaint();
    }
    
    public void setHighlight(int index1, int index2) {
        highlightIndices[0] = index1;
        highlightIndices[1] = index2;
        highlightIndices[2] = -1;
    }
    
    public void setHighlight(int index1, int index2, int index3) {
        highlightIndices[0] = index1;
        highlightIndices[1] = index2;
        highlightIndices[2] = index3;
    }
    
    public void clearHighlight() {
        highlightIndices[0] = highlightIndices[1] = highlightIndices[2] = -1;
    }
    
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        
        if (array == null || array.length == 0) return;
        
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        int width = getWidth();
        int height = getHeight();
        int barWidth = Math.max(1, width / array.length);
        int maxHeight = height - 20;
        
        // Find max value for scaling
        int maxValue = 0;
        for (int value : array) {
            maxValue = Math.max(maxValue, value);
        }
        
        // Draw bars
        for (int i = 0; i < array.length; i++) {
            int barHeight = (int) ((double) array[i] / maxValue * maxHeight);
            int x = i * barWidth;
            int y = height - barHeight - 10;
            
            // Determine color
            Color barColor = Color.WHITE;
            for (int j = 0; j < highlightIndices.length; j++) {
                if (i == highlightIndices[j]) {
                    barColor = highlightColors[j];
                    break;
                }
            }
            
            // Draw bar with gradient effect
            GradientPaint gradient = new GradientPaint(
                x, y, barColor,
                x, y + barHeight, barColor.darker()
            );
            g2d.setPaint(gradient);
            g2d.fillRect(x, y, barWidth - 1, barHeight);
            
            // Draw border
            g2d.setColor(Color.GRAY);
            g2d.drawRect(x, y, barWidth - 1, barHeight);
        }
        
        // Draw legend
        drawLegend(g2d);
    }
    
    private void drawLegend(Graphics2D g2d) {
        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Arial", Font.PLAIN, 12));
        
        int x = 10;
        int y = 20;
        
        if (highlightIndices[0] != -1) {
            g2d.setColor(highlightColors[0]);
            g2d.fillRect(x, y - 10, 15, 10);
            g2d.setColor(Color.WHITE);
            g2d.drawString("Comparing/Current", x + 20, y);
            y += 15;
        }
        
        if (highlightIndices[1] != -1) {
            g2d.setColor(highlightColors[1]);
            g2d.fillRect(x, y - 10, 15, 10);
            g2d.setColor(Color.WHITE);
            g2d.drawString("Comparing/Pivot", x + 20, y);
            y += 15;
        }
        
        if (highlightIndices[2] != -1) {
            g2d.setColor(highlightColors[2]);
            g2d.fillRect(x, y - 10, 15, 10);
            g2d.setColor(Color.WHITE);
            g2d.drawString("Auxiliary", x + 20, y);
        }
    }
}
