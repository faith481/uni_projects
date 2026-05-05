#include <stdio.h>

int main() {
    int arr[100], i, n;
    int *ptr;
    int max;

    printf("Enter number of elements: ");
    scanf("%d", &n);

    printf("Enter %d elements: \n", n);

    for (i = 0; i < n; i++) {
        scanf("%d", &arr[i]);
    }

    ptr = arr; // pointer points to first element
    max = *ptr; // assume first element is the largest

    for (i = 1; i < n; i++) {
        if (*(ptr + i) > max) {
            max = *(ptr + i);
        }
    }
    printf("Largest element  = %d\n", max);
    return 0;
}