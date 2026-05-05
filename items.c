#include <stdio.h>

struct Item
{
    char name[40];
    int quantity;
    float price;
};
int main () {
    int i;
    int n;
    float total = 0;

    printf("Enter number of items: ");
    scanf("%d", &n);
    struct Item items[n]; //Array of structures

    for (i = 0; i < n; i++) {
        printf("\n Enter details for item %d\n", i + 1);

        printf("Item Name: ");
        scanf(" %[^\n]", items[i].name);

        printf("Quantity: ");
        scanf("%d", &items[i].quantity);

        printf("Price per unit: ");
        scanf("%f", &items[i].price);

        total += items[i].quantity * items[i].price;
    }
    printf("\n-------------Items Details----------------\n");
    printf("Name\tQuantity\tPrice\tAmount\n");
    for (i = 0; i < n; i++) {
        float amount = items[i].quantity * items[i].price;
        printf("%s\t%d\t\t%.2f\t%.2f\n", items[i].name, items[i].quantity, items[i].price, amount);
    }
    printf("\nGrand Total: %.2f\n", total);
    return 0;
}