#include <iostream>
#include<math.h>
using namespace std;
struct point
{
    int x;
    int y;

};
double brute_force(struct point s[],int k)
{
    double min=9999999999;
    for(int i=0;i<k-1;i++)
    {
        
        for(int j=i+1;j<k;j++)
        {
            double d=sqrt((double)((s[i].x-s[j].x)*(s[i].x-s[j].x)) + ( (s[i].y-s[j].y)*(s[i].y-s[j].y)));
            if(min>d)
            {
                min=(d);
            }
        }
    }
    return min;
}
double closest_pair(struct point p[],double start,double end)
{
    int mid;
    double ld,rd;
    double bd,d;
    int k=0;
    struct point s[10];
    if(end>start+1)
    {
        mid=(start+end)/2;
        ld=closest_pair( p ,start,mid);
        rd=closest_pair(p,mid+1,end);
        d=ld>rd?rd:ld;

    
        for(int i=start;i<= end ;i++)
        {
            if(abs(p[i].x-p[mid].x)<d)
            {
                s[k++]=p[i];
            }
        }
        bd=brute_force(s,k);
        return bd>d?d:bd;
    }
    else{
        return brute_force(p,end+1);
    }
}


int main()
{
    int n;
    cout<<"enter number of points"<<endl;
    cin>>n;
    struct point p[n];
    for(int i=0;i<n;i++)
    {
        cin>>p[i].x;
        cin>>p[i].y;

    }
    double d=closest_pair(p,0,n);
    cout<<d<<endl;
}