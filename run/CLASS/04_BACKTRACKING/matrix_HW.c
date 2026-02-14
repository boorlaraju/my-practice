#include<stdio.h>

// static int k=0;

void fill(int n,int m[n][n],int p,int k)
{
    if(p<n)
    {
        for(int i=0;i<n-p;i++)
        {
            m[i][i+p]=++k;
        }
        fill(n,m,p+1,k);
    }
}

void main()
{
    int n;
    printf("Enter the size of matrix: ");
    scanf("%d",&n);
    int m[n][n];
    int p=0;
    int k=0;

    for(int i=0;i<n;i++)
    {
        for(int j=0;j<n;j++)
        {
            m[i][j]=0;
        }
    }

    fill(n,m,p,k);


    for(int i=0;i<n;i++)
    {
        for(int j=0;j<n;j++)
        {
            printf("%d    ",m[i][j]);
        }
        printf("\n");
    }
}