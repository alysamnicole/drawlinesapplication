/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package drawlines;


/**
 *
 * @author alysamiller
 */


import javax.swing.JPanel;
import java.awt.Graphics;

public class GridPanel extends JPanel {
    private static final int GRID_SIZE = 5; // 5x5 grid
    private static final int CELL_SIZE = 100; // Adjust cell size
    
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        
        int panelSize = GRID_SIZE * CELL_SIZE;
        
        // Draw vertical lines
        for (int i = 0; i<= GRID_SIZE; i++) {
            int x = i * CELL_SIZE;
            g.drawLine(x, 0, x, panelSize);
        }
        
        // Draw horizontal lines
        for (int i = 0; i <= GRID_SIZE; i++) {
            int y = i * CELL_SIZE;
            g.drawLine(0, y, panelSize, y);
        }
    }
    
    @Override
    public java.awt.Dimension getPreferredSize() {
        return new java.awt.Dimension(GRID_SIZE * CELL_SIZE, GRID_SIZE * CELL_SIZE);
    }
}