#include<bits/stdc++.h>
#include<math.h>
#include <climits>

using namespace std;
class point 
{
    public :
    int x,y;
    point(int a,int b )
    {
        x=a;
        y=b;
    }
};
int main()
{
    cout<<"enter no of points ";
    int n;
    cin>>n;
    point *p[n];
    cout<<"enter the points x,y ";
    for(int i=0;i<n;i++)
    {
        int x,y;
        cin>>x;
        cin>>y;
        p[i]=new point(x,y);
    }

    int min=INT_MAX;
    int x1,x2,y1,y2;
    int arr[n];
    int sum;
    for(int i=0;i<n;i++)
    {
        sum=0;
        for(int j=0;j<n;j++)
        {
            int d=sqrt((p[i]->x-p[j]->x)*(p[i]->x-p[j]->x)+(p[i]->y-p[j]->y)*(p[i]->y-p[j]->y));
            // if(min>d)
            // {
            //     min=d;
            //     x1=p[i]->x;
            //     x2=p[j]->x;
            //     y1=p[i]->y;
            //     y2=p[j]->y;
            // }
            sum=sum+d;

        }
        arr[i]=sum;
    }
    
    // cout<<" x1 "<<x1<<"  "<<"y1 :"<<y1<<endl;
    // cout<<" x2 "<<x2<<"  "<<"y2 :"<<y2<<endl;
    // cout<<"min distance = "<<min;
    for(int i=0;i<n;i++)
    {
        cout<<arr[i]<<" ";
    }
    

    
}