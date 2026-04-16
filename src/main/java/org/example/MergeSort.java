package org.example;
    public class MergeSort{
        static void merge(int arr[], int l, int m, int r) {
            int i = l, j = m + 1, k = 0;
            int temp[] = new int[r - l + 1];

            while (i <= m && j <= r) {
                if (arr[i] < arr[j]) {
                    temp[k++] = arr[i++];
                } else {
                    temp[k++] = arr[j++];
                }
            }

            while (i <= m) temp[k++] = arr[i++];
            while (j <= r) temp[k++] = arr[j++];

            for (i = l, k = 0; i <= r; i++, k++) {
                arr[i] = temp[k];
            }
        }

        static void sort(int arr[], int l, int r) {
            if (l < r) {
                int m = (l + r) / 2;
                sort(arr, l, m);
                sort(arr, m + 1, r);
                merge(arr, l, m, r);
            }
        }

        public static void main(String[] args) {
            int arr[] = {5, 2, 4, 1, 3};

            sort(arr, 0, arr.length - 1);

            for (int x : arr) {
                System.out.print(x + " ");
            }
        }
    }
