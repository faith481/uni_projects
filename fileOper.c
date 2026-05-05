#include <stdio.h>

int main() {
    FILE *fp;  // File pointer
    char text[100];

    //Open file for writing
    fp = fopen("example.txt", "w");
    if (fp == NULL) {
        printf("Error opening file for writing!\n");
        return 1;
    }

    printf("Enter a line of text to write to the file: ");
    fgets(text, sizeof(text), stdin);

    fprintf(fp, "%s", text);  // Write text to file
    fclose(fp);               // Close file after writing

    // Open file for reading
    fp = fopen("example.txt", "r");
    if (fp == NULL) {
        printf("Error opening file for reading!\n");
        return 1;
    }

    printf("\nContents of the file:\n");
    while (fgets(text, sizeof(text), fp) != NULL) {  // Read line by line
        printf("%s", text);
    }

    fclose(fp);  // Close file after reading

    return 0;
}