/*
* Line by line explanation for the solution to LeetCode Problem #969:Pancake Sorting
* CS 242 - Project #3
* - Safwan C
*/

class Solution3 {
    
    // Sorts an array using only "pancake flips", reversing a prefix of the array.
    // Returns a sequence of k-values where each k represents flipping the first k elements.
    // 
    // Algorithm: Repeatedly find the maximum element in the unsorted portion,
    // flip it to the front, then flip it to its correct final position.
      
    // @param arr: The array to sort (will be modified in place)
    // @return: List of flip operations (k-values) needed to sort the array
    
    public List<Integer> pancakeSort(int[] arr) {
        // Initialize a list to store our sequence of flip operations
        List<Integer> flips = new ArrayList<>();
        
        // Start from the end of array and work backwards
        // size represents the boundary of the unsorted portion
        // Place the largest unsorted element at position (size-1) in each iteration
        for (int size = arr.length; size > 1; size--) {
            // Find the index of the maximum element in arr[0.. size-1]
            // This is the element we want to move to position (size-1)
            int maxIdx = 0;  // Assume first element is max initially
            
            // Scan through the unsorted portion to find actual maximum
            for (int i = 1; i < size; i++) {
                // If current element is larger than our current max, update maxIdx
                if (arr[i] > arr[maxIdx]) {
                    maxIdx = i;
                }
            }
            
            // If the maximum is already in its correct final position, skip it
            // No flips needed for this element
            if (maxIdx == size - 1) {
                continue;  // Move to next iteration
            }
            
            // Step 1: Move the maximum element to the front (if not already there)
            if (maxIdx != 0) {
                // Flip the subarray from index 0 to maxIdx
                // This brings the maximum element to the front (index 0)
                flip(arr, maxIdx);
                
                // Record this flip operation
                // Add (maxIdx + 1) because the problem uses 1-based indexing
                // k represents "flip the first k elements"
                flips.add(maxIdx + 1);
            }
            
            // Step 2: Now that max is at front, flip to move it to its final position
            // Flip the entire unsorted portion: arr[0..size-1]
            // This moves the max element from front to position (size-1)
            flip(arr, size - 1);
            
            // Record this flip operation using 1-based indexing for the problem format
            flips.add(size);
        }
        
        // Return the complete sequence of flip operations
        return flips;
    }
    
    // Helper method that performs a pancake flip operation.
    // Reverses the elements from index 0 to end (inclusive).
    // 
    // Example: arr = [3, 2, 4, 1], flip(arr, 2)
    // Reverses [3, 2, 4] to get [4, 2, 3, 1]
     
    // @param arr: The array to flip (modified in place)
    // @param end: The ending index of the flip (inclusive)
    
    private void flip(int[] arr, int end) {
        // Use two pointers: start from beginning and end
        int start = 0;
        
        // Continue swapping until pointers meet in the middle
        while (start < end) {
            // Store the element at start position temporarily
            int temp = arr[start];
            
            // Move element from end position to start position
            arr[start] = arr[end];
            
            // Move the temporarily stored element to end position
            arr[end] = temp;
            
            // Move start pointer forward (towards the middle)
            start++;
            
            // Move end pointer backward (towards the middle)
            end--;
        }
        // After the loop, the subarray arr[0.. end] is reversed
    }
}