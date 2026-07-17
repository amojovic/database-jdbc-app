#include <stdio.h>
#include <stdlib.h>
#include <string.h>

int main(int argc, char* argv[])
{
    char c;
    if(argc == 1) { printf("Daj argument\n"); return 0; }
    int n = atoi(argv[1]);
    
    int* niz = malloc(n * sizeof(int));

    for(int i = 0; i < n; i++) {
        c = getchar(); getchar();
        niz[i] = c;
    }

    int sum = 0;
    for(int i = 0; i < n; i++) sum += niz[i];
    printf("avg: %d (%c)", sum / n, sum / n);

    free(niz);
}