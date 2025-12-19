package sortingVisualizer;


import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class SortingVisualizer extends JFrame {
    private VisualizationPanel visualPanel;
    private JButton bubbleButton, mergeButton, insertionButton, quickButton, selectionButton;
    private JButton shuffleButton, resetButton;
    private JSlider speedSlider, sizeSlider;
    private JLabel statusLabel;
    
    private int[] array;
    private int arraySize = 100;
    private int delay = 50;
    private boolean isSorting = false;
    
    public SortingVisualizer() {
//        initializeGUI();
//        generateRandomArray();
    	initializeGUI();

    	// ✅ Delay array generation until the frame is shown and layout is ready
    	SwingUtilities.invokeLater(() -> generateRandomArray());

    }
    
    private void initializeGUI() {
        setTitle("Sorting Algorithm Visualizer");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        
        // Create visualization panel
        visualPanel = new VisualizationPanel();
        add(visualPanel, BorderLayout.CENTER);
        
        // Create control panel
        JPanel controlPanel = createControlPanel();
        add(controlPanel, BorderLayout.SOUTH);
        
        // Status bar
        statusLabel = new JLabel("Ready to sort");
        statusLabel.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        add(statusLabel, BorderLayout.NORTH);
        
        setSize(1200, 700);
        setLocationRelativeTo(null);
    }
    
    private JPanel createControlPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        panel.setBorder(BorderFactory.createTitledBorder("Controls"));
        
        // Sorting algorithm buttons
        bubbleButton = new JButton("Bubble Sort");
        mergeButton = new JButton("Merge Sort");
        insertionButton = new JButton("Insertion Sort");
        quickButton = new JButton("Quick Sort");
        selectionButton = new JButton("Selection Sort");
        
        // Control buttons
        shuffleButton = new JButton("Shuffle");
        resetButton = new JButton("Reset");
        
        // Sliders
        speedSlider = new JSlider(1, 100, 50);
        speedSlider.setBorder(BorderFactory.createTitledBorder("Speed"));
        
        sizeSlider = new JSlider(10, 300, 100);
        sizeSlider.setBorder(BorderFactory.createTitledBorder("Array Size"));
        
        // Add action listeners
        bubbleButton.addActionListener(e -> startSort("Bubble"));
        mergeButton.addActionListener(e -> startSort("Merge"));
        insertionButton.addActionListener(e -> startSort("Insertion"));
        quickButton.addActionListener(e -> startSort("Quick"));
        selectionButton.addActionListener(e -> startSort("Selection"));
        
        shuffleButton.addActionListener(e -> shuffleArray());
        resetButton.addActionListener(e -> resetArray());
        
        speedSlider.addChangeListener(e -> delay = 101 - speedSlider.getValue());
        sizeSlider.addChangeListener(e -> {
            if (!isSorting) {
                arraySize = sizeSlider.getValue();
                generateRandomArray();
            }
        });
        
        // Layout components
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(bubbleButton, gbc);
        gbc.gridx = 1;
        panel.add(mergeButton, gbc);
        gbc.gridx = 2;
        panel.add(insertionButton, gbc);
        gbc.gridx = 3;
        panel.add(quickButton, gbc);
        gbc.gridx = 4;
        panel.add(selectionButton, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(shuffleButton, gbc);
        gbc.gridx = 1;
        panel.add(resetButton, gbc);
        
        gbc.gridx = 2; gbc.gridwidth = 2;
        panel.add(speedSlider, gbc);
        gbc.gridx = 4; gbc.gridwidth = 1;
        panel.add(sizeSlider, gbc);
        
        return panel;
    }
    
    private void generateRandomArray() {
        array = new int[arraySize];
        Random random = new Random();
        for (int i = 0; i < arraySize; i++) {
            array[i] = random.nextInt(visualPanel.getHeight() - 50) + 10;
        }
        visualPanel.setArray(array);
        repaint();
    }
    
    private void shuffleArray() {
        if (!isSorting) {
            generateRandomArray();
            statusLabel.setText("Array shuffled");
        }
    }
    
    private void resetArray() {
        if (!isSorting) {
            for (int i = 0; i < arraySize; i++) {
                array[i] = i * (visualPanel.getHeight() - 60) / arraySize + 10;
            }
            visualPanel.setArray(array);
            repaint();
            statusLabel.setText("Array reset to sorted state");
        }
    }
    
    private void startSort(String algorithm) {
        if (!isSorting) {
            isSorting = true;
            setButtonsEnabled(false);
            statusLabel.setText("Sorting with " + algorithm + " Sort...");
            
            SwingWorker<Void, Void> worker = new SwingWorker<Void, Void>() {
                @Override
                protected Void doInBackground() throws Exception {
                    SortingAlgorithms sorter = new SortingAlgorithms(array, visualPanel, delay);
                    
                    switch (algorithm) {
                        case "Bubble":
                            sorter.bubbleSort();
                            break;
                        case "Merge":
                            sorter.mergeSort(0, array.length - 1);
                            break;
                        case "Insertion":
                            sorter.insertionSort();
                            break;
                        case "Quick":
                            sorter.quickSort(0, array.length - 1);
                            break;
                        case "Selection":
                            sorter.selectionSort();
                            break;
                    }
                    return null;
                }
                
                @Override
                protected void done() {
                    isSorting = false;
                    setButtonsEnabled(true);
                    statusLabel.setText(algorithm + " Sort completed!");
                }
            };
            worker.execute();
        }
    }
    
    private void setButtonsEnabled(boolean enabled) {
        bubbleButton.setEnabled(enabled);
        mergeButton.setEnabled(enabled);
        insertionButton.setEnabled(enabled);
        quickButton.setEnabled(enabled);
        selectionButton.setEnabled(enabled);
        shuffleButton.setEnabled(enabled);
        resetButton.setEnabled(enabled);
        sizeSlider.setEnabled(enabled);
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }
            new SortingVisualizer().setVisible(true);
        });
    }
}