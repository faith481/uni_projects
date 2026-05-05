#include <stdio.h>

int main ()
{
    double C;
    double F;

    printf("Enter the value for C: ");
    scanf("%lf\n", &C);

    F = (9/5 * C) + 32;

    printf("The value of F is: %lf\n", F);
    return 0;
}