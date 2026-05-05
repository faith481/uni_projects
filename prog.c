#include <stdio.h>

int main () {
    int number;


    printf("Enter number: ");
    scanf("%d", &number);

    (number % 2 == 0) ? printf("The number is even") : printf("The number is odd");
    /*printf("Enter number: ");
    scanf("%lf", &number);

    if (number > 0)
    printf("The number is positive");
    else if (number < 0)
    printf("The number is negative");
    else if (number == 0)
    printf("The number is 0");*/

    return 0;
}