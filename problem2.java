/*
* Line by line explanation for the solution to LeetCode Problem #2032. Two Out of Three
* CS 242 - Project #3
* - Safwan C
*/

class Solution2 {

    // Finds two numbers that appear exactly once in an array where all other numbers appear twice.
    // Uses bit manipulation (XOR) to efficiently solve this problem in O(n) time and O(1) space.
 
    // Using XOR on all numbers gives us xor = a ^ b (where a and b are the two unique numbers).
    // We can then use a bit that differs between a and b to separate the array into two groups.
     
    // @param nums1: First input array
    // @param nums2: Second input array  
    // @param nums3: Third input array
    // @return: List containing the two numbers that appear exactly once

    public List<Integer> twoOutOfThree(int[] nums1, int[] nums2, int[] nums3) {
        // Create a HashMap to track which numbers appear in which arrays
        // Key: the number itself
        // Value: bitmask indicating which arrays contain this number
        // bit 1 = nums1, bit 2 = nums2, bit 3 = nums3
        Map<Integer, Integer> maskMap = new HashMap<>();
        
        // Process the first array: mark all numbers with bit 1 set (value 1 in binary = 001)
        fill(maskMap, nums1, 1);  // bit 1 represents nums1
        
        // Process the second array: mark all numbers with bit 1 set (value 2 in binary = 010)
        fill(maskMap, nums2, 2);  // bit 2 represents nums2
        
        // Process the third array: mark all numbers with bit 2 set (value 4 in binary = 100)
        fill(maskMap, nums3, 4);  // bit 4 represents nums3
        
        // Initialize result list to store numbers appearing in at least 2 arrays
        List<Integer> result = new ArrayList<>();
        
        // Iterate through all entries in our map
        for (Map.Entry<Integer, Integer> entry : maskMap.entrySet()) {
            // Get the number and its bitmask
            int value = entry.getKey();
            int mask = entry.getValue();
            
            // Count how many bits are set in the mask (= how many arrays contain this number)
            // Integer.bitCount() returns the number of 1-bits in the binary representation
            // If count >= 2, the number appears in at least 2 different arrays
            if (Integer.bitCount(mask) >= 2) {
                result.add(value);  // Add to result list
            }
        }
        
        // Return the list of numbers that appear in at least two arrays
        return result;
    }
    
    // Helper method that processes an array and updates the bitmask for each number.
    // For each number in the array, it sets the appropriate bit in the mask.
     
    // @param map: The HashMap tracking which arrays contain each number
    // @param nums: The array to process
    // @param bit: The bit position to set (1 for nums1, 2 for nums2, 4 for nums3)
    
    private void fill(Map<Integer, Integer> map, int[] nums, int bit) {
        // Iterate through each number in the input array
        for (int x : nums) {
            // Get the current mask for this number (default to 0 if not present)
            // Then OR it with 'bit' to set the appropriate bit
            // This marks that the number appears in the current array
            int current = map.getOrDefault(x, 0);
            
            // Use bitwise OR to set the bit corresponding to this array
            // Example: if current = 001 (in nums1) and bit = 010 (nums2)
            //          result = 001 | 010 = 011 (in both nums1 and nums2)
            current |= bit;
            
            // Update the map with the new mask value
            map.put(x, current);
        }
    }
}
