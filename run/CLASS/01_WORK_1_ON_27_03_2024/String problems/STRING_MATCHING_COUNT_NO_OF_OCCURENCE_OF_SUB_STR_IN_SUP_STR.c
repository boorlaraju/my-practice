#include<stdio.h>
#include<string.h>

void main()
{
    char sup[]="abcabcabcdabcdabcdabcd";
    char sub[]="abcd"; int count=0;

    for(int i=0;i<=strlen(sup)-strlen(sub);i++)
    {
        if(sup[i]==sub[0])
        {
            int f=0;
            for(int j=0;j<strlen(sub);j++)
            {
                if(sup[i+j]!=sub[j])
                {
                    f=1;
                    break;
                }
            }
            if(f==0)
            {
                count++;
            }
        }
    }
    // printf("COUNT: %d",count);
    printf("%d",strlen(sup)-strlen(sub));
}