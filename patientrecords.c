#include <stdio.h>
#include <stdlib.h>

struct patient {
    int ID;
    char Name[50];
    float temperature;
};

int main() {
    struct patient p[3];
    int i;
    FILE *fp;

    //open file for writing
    fp = fopen("patient.txt", "w");

    if (fp == NULL) {
        printf("File cannot be opened\n");
        return 1;
    }


    for (i = 0; i < 3; i++) {
    printf("\n Enter details for patient%d\n", i + 1);

    printf("patientID:" );
    scanf("%d", &p[i].ID);

    printf("patientName:" );
    scanf(" %s", p[i].Name);

    printf("Temperature:" );
    scanf("%f", &p[i].temperature);

    /*write to file*/
    fprintf(fp, "%d %s %.2f\n", p[i].ID, p[i].Name, p[i].temperature);
    }
    fclose(fp);
    printf("Records saved successfully to patient.txt \n");
    
    return 0;
}