#include<stdio.h>
#include<string.h>

void main()
{
    char sup[]="abcdef";
    char sub[]="fed";

    // printf("%d",strlen(sup)-strlen(sub));
    int f1=0; int ind;
    for(int i=strlen(sup);i>=strlen(sub);i--)
    {
        if(sub[0]==sup[i])
        {
            int f=0;
            for(int j=0;j<strlen(sub);j++)
            {
                if(sub[j]!=sup[i-j])
                {
                    f=1;
                    break;
                }
            }
            if(f==0)
            {
                f1=1;
                ind=i;
            }
        }
    }
    if(f1==1)
    {
        printf("Found at %d ",ind);
    }
    else
    {
        printf("Not Found !");
    }
}