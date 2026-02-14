#include<stdio.h>
#include<string.h>
void main()
{
    char str[]="mlkjihgfedcba";
    int l=0;
    int r=strlen(str)-1;
    while (l<r)
    {
        char temp=str[l];
        str[l]=str[r];
        str[r]=temp;
        l++;r--;
    }
    // printf("%s",str);
    char* p=str;
    printf("%s",p);
}