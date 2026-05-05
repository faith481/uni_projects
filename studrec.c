#include <stdio.h>

struct student {
    int regNo;
    char name[50];
    float score;
};

int main() {
    struct student s;
    FILE *fp;
    int i, n;

    /* Open file for writing */
    fp = fopen("students.txt", "w");

    if (fp == NULL) {
        printf("File cannot be opened!\n");
        return 1;
    }

    printf("Enter number of students: ");
    scanf("%d", &n);
    getchar(); // clear newline

    for (i = 0; i < n; i++) {
        printf("\nEnter details for student %d\n", i + 1);

        printf("Registration Number: ");
        scanf("%d", &s.regNo);
        getchar();

        printf("Name: ");
        scanf(" %[^\n]", s.name);
        getchar();

        printf("Score: ");
        scanf("%f", &s.score);

        /* Write to file */
        fprintf(fp, "%d %s %.2f\n", s.regNo, s.name, s.score);
    }

    fclose(fp);

    /* Open file for reading */
    fp = fopen("students.txt", "r");

    if (fp == NULL) {
        printf("File cannot be opened!\n");
        return 1;
    }

    printf("\n--- Student Records from File ---\n");

    while (fscanf(fp, "%d %s %f", &s.regNo, s.name, &s.score) != EOF) {
        printf("Reg No: %d\n", s.regNo);
        printf("Name: %s\n", s.name);
        printf("Score: %.2f\n\n", s.score);
    }

    fclose(fp);
    printf("Records saved successfully");
    return 0;
}
