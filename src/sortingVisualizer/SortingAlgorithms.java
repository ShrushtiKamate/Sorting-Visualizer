package sortingVisualizer;

import javax.swing.SwingUtilities;

public class SortingAlgorithms {
    private int[] array;
    private VisualizationPanel panel;
    private int delay;
    
    public SortingAlgorithms(int[] array, VisualizationPanel panel, int delay) {
        this.array = array;
        this.panel = panel;
        this.delay = delay;
    }
    
    private void updateVisualization(int... indices) {
        SwingUtilities.invokeLater(() -> {
            if (indices.length == 2) {
                panel.setHighlight(indices[0], indices[1]);
            } else if (indices.length == 3) {
                panel.setHighlight(indices[0], indices[1], indices[2]);
            } else {
                panel.clearHighlight();
            }
            panel.setArray(array);
        });
        
        try {
            Thread.sleep(delay);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    
    public void bubbleSort() {
        int n = array.length;
        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < n - i - 1; j++) {
                updateVisualization(j, j + 1);
                
                if (array[j] > array[j + 1]) {
                    // Swap elements
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                    swapped = true;
                    updateVisualization(j, j + 1);
                }
            }
            if (!swapped) break;
        }
        updateVisualization(); // Clear highlights
    }
    
    public void insertionSort() {
        int n = array.length;
        for (int i = 1; i < n; i++) {
            int key = array[i];
            int j = i - 1;
            
            updateVisualization(i);
            
            while (j >= 0 && array[j] > key) {
                updateVisualization(j, j + 1);
                array[j + 1] = array[j];
                j--;
                updateVisualization(j + 1);
            }
            array[j + 1] = key;
            updateVisualization(j + 1);
        }
        updateVisualization(); // Clear highlights
    }
    
    public void selectionSort() {
        int n = array.length;
        for (int i = 0; i < n - 1; i++) {
            int minIdx = i;
            updateVisualization(i, minIdx);
            
            for (int j = i + 1; j < n; j++) {
                updateVisualization(i, j, minIdx);
                if (array[j] < array[minIdx]) {
                    minIdx = j;
                }
            }
            
            if (minIdx != i) {
                int temp = array[i];
                array[i] = array[minIdx];
                array[minIdx] = temp;
                updateVisualization(i, minIdx);
            }
        }
        updateVisualization(); // Clear highlights
    }
    
    public void quickSort(int low, int high) {
        if (low < high) {
            int pivotIndex = partition(low, high);
            quickSort(low, pivotIndex - 1);
            quickSort(pivotIndex + 1, high);
        }
        if (low == 0 && high == array.length - 1) {
            updateVisualization(); // Clear highlights when completely done
        }
    }
    
    private int partition(int low, int high) {
        int pivot = array[high];
        int i = low - 1;
        
        for (int j = low; j < high; j++) {
            updateVisualization(j, high, i + 1);
            if (array[j] <= pivot) {
                i++;
                if (i != j) {
                    int temp = array[i];
                    array[i] = array[j];
                    array[j] = temp;
                    updateVisualization(i, j, high);
                }
            }
        }
        
        int temp = array[i + 1];
        array[i + 1] = array[high];
        array[high] = temp;
        updateVisualization(i + 1, high);
        
        return i + 1;
    }
    
    public void mergeSort(int left, int right) {
        if (left < right) {
            int mid = left + (right - left) / 2;
            
            mergeSort(left, mid);
            mergeSort(mid + 1, right);
            merge(left, mid, right);
        }
        if (left == 0 && right == array.length - 1) {
            updateVisualization(); // Clear highlights when completely done
        }
    }
    
    private void merge(int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;
        
        int[] leftArray = new int[n1];
        int[] rightArray = new int[n2];
        
        for (int i = 0; i < n1; i++) {
            leftArray[i] = array[left + i];
        }
        for (int j = 0; j < n2; j++) {
            rightArray[j] = array[mid + 1 + j];
        }
        
        int i = 0, j = 0, k = left;
        
        while (i < n1 && j < n2) {
            updateVisualization(left + i, mid + 1 + j, k);
            
            if (leftArray[i] <= rightArray[j]) {
                array[k] = leftArray[i];
                i++;
            } else {
                array[k] = rightArray[j];
                j++;
            }
            k++;
            updateVisualization(k - 1);
        }
        
        while (i < n1) {
            updateVisualization(k);
            array[k] = leftArray[i];
            i++;
            k++;
        }
        
        while (j < n2) {
            updateVisualization(k);
            array[k] = rightArray[j];
            j++;
            k++;
        }
    }
}