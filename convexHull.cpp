#include<iostream>
#include <bits/c++config.h>
using namespace std;
struct point
{
    int x,y;
};
int main()
{
    cout<<"enter no. of points"<<endl;
    int n;
    cin>>n;
    struct point p[n];
    cout<<"enter no. of points"<<endl;
    for(int i=0;i<n;i++)
    {
        cin>>p[i].x;
        cin>>p[i].y;
    }
    int arr[n];
    for(int i=0;i<n;i++)
    {
        arr[i]=-1;
    }

    int x1,x2,y1,y2,a,b,c,found;
    for(int i=0;i<n-1;i++)
    {
        for(int j=i+1;j<n;j++)
        {
            int neg=0,pos=0;
            int found=0;
            a=p[j].y-p[i].y;
            b=p[i].x-p[j].x;
            c=p[i].x*p[j].y -p[j].x*p[i].y;
            for(int k=0;k<n;k++)
            {
                
                if((a*p[k].x+b*p[k].y-c)<0)
                {
                    neg++;
                }
                else if((a*p[k].x+b*p[k].y-c)>0)
                {
                    pos++;
                }

                // if((a*p[k].x+b*p[k].y+c)==0)
                // {
                //     found=1;
                // }
               
            }
            if((pos==0 || neg==0) )
            {
                if(arr[i]==-1)
                {
                    cout<<"x1:"<<p[i].x<<"y1:"<<p[i].y<<endl;
                    arr[i]=1;
                }
                if(arr[j]==-1)
                {
                    cout<<"x2:"<<p[j].x<<"y2:"<<p[j].y<<endl;
                    arr[j]=1;

                }
                
                
            }
            // if(found==1)
            // {
            //     cout<<"x1:"<<p[i].x<<"y1:"<<p[i].y<<endl;
            //     cout<<"x2:"<<p[j].x<<"y2:"<<p[j].y<<endl;
            // }
            

        }

    }

}