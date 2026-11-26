// подается отсортированный массив и массив с числами
// на выходе массив с числами, которые максимально близки к числам из 2 массива
// скорость - O(m * log n), память - O(m), где m = queries.length
public class ClosestFinder {
    public static int[] findClosest(int[] sorted, int[] queries) {
        int[] result = new int[queries.length];
        for (int i = 0; i < queries.length; i++) {
            int x = queries[i];
            int left = 0;
            int right = sorted.length - 1;
            // ищем первый индекс, где sorted[left] >= x
            while (left < right) {
                int mid = (left + right) / 2;
                if (sorted[mid] < x) {
                    left = mid + 1;
                } else {
                    right = mid;
                }
            }
            // left - первый элемент больше x
            // надо глянуть расстояние между элементом ближайшими элементами
            int best = sorted[left];
            if (left > 0 && Math.abs(sorted[left - 1] - x) <= Math.abs(sorted[left] - x)) {
                best = sorted[left - 1];
            }
            result[i] = best;
        }
        return result;
    }
}