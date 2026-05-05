#include <stdio.h>
#include <ctype.h>

int main() {
    FILE *fp;
    char ch;
    int wordCount = 0;
    int inWord = 0;

    /*Open this file for reading*/
    fp = fopen("data.txt", "r");
    
    if (fp == NULL)
    {
        printf("File cannot be opened");
        return 1;
    }
    while (((ch = fgetc(fp))) != EOF)
    {
        if (isspace(ch)) {
            inWord = 0;
        } else if (inWord == 0) {
            inWord = 1;
            wordCount++;
        }
    }
    fclose(fp);
    printf("Number of words in the file: %d\n", wordCount);
    return 0;
}