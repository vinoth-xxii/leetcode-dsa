class Solution {

    public Stack<Integer> updateStack(Stack<Integer> stack, int currentValue){
        if(!stack.isEmpty() && stack.peek() < currentValue){
            stack.pop();
            updateStack(stack, currentValue);
        }
        return stack;
    }

    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        Map<Integer, Integer> valuesOfNextGreater = new HashMap<>();
        Stack<Integer> aStack = new Stack<>();

        for(int i = nums2.length - 1; i >= 0; i--){
            aStack = updateStack(aStack, nums2[i]);
            int value = (aStack.isEmpty()) ? -1 : aStack.peek();
            valuesOfNextGreater.put(nums2[i], value);

            aStack.push(nums2[i]);

        }

        int result[] = new int[nums1.length];

        for(int i = 0; i < nums1.length; i++){
            result[i] = valuesOfNextGreater.get(nums1[i]);
        }

        return result;
    }
}