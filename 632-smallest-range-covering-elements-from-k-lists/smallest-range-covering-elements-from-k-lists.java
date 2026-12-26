


class Solution {
    public int[] smallestRange(List<List<Integer>> nums) {

        // Min heap: {value, listIndex, elementIndex}
        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a[0], b[0])
        );

        int right = Integer.MIN_VALUE;

        int resLeft = 0;
        int resRight = Integer.MAX_VALUE;

        // Fill first element from each list into heap
        for (int i = 0; i < nums.size(); i++) {

            int val = nums.get(i).get(0);

            pq.offer(new int[]{val, i, 0});

            right = Math.max(right, val);
        }

        // Process heap
        while (pq.size() == nums.size()) {

            // Get minimum element
            int[] curr = pq.poll();

            int left = curr[0];
            int listIdx = curr[1];
            int eleIdx = curr[2];

            // Update smallest range
            if (right - left < resRight - resLeft) {
                resLeft = left;
                resRight = right;
            }

            // Move to next element in the same list
            eleIdx++;

            // If list is exhausted, stop
            if (eleIdx == nums.get(listIdx).size()) {
                break;
            }

            int nextVal = nums.get(listIdx).get(eleIdx);

            // Add next element to heap
            pq.offer(new int[]{nextVal, listIdx, eleIdx});

            // Update maximum element
            right = Math.max(right, nextVal);
        }

        return new int[]{resLeft, resRight};
    }
}
