#include<iostream>
#include<math.h>
using namespace std;
struct point
{
    int x;
    int y;
};

int main()
{
    cout<<"enter no of points"<<endl;
    int n;
    cin>>n;
    point a[n];
    for(int i=0;i<n;i++)
    {
        cin>>a[i].x;
        cin>>a[i].y;
    }

}