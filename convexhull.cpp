#include<bits/stdc++.h>
using namespace std;
class point{

    public:
    int x;
    int y;
    point(int a,int b)
    {
        x=a;
        y=b;
    }
};

int main()
{
    int n;
    cout<<"enter no. of points :";
    cin>>n;
    point* p[n];
    for(int i=0;i<n;i++)
    {
        int x,y;
        cin>>x;
        cin>>y;
         p[i]= new point(x,y);
    }

    // convex hull
    for(int i=0;i<n-1;i++)
    {
        for(int j=i+1;j<n;j++)
        {
            int a=p[j]->y-p[i]->y;
            int b=p[i]->x-p[j]->x;
            int c=p[i]->x*p[j]->y - p[i]->y*p[j]->x;
            int nn=0,np=0;
            for(int k=0;i<n-3;k++)
            {
                cout<<p[k]->x<<"  "<<p[k]->y<<endl;
                if((a* (p[k]->x )+ b* (p[k]->y) -c )>0)
                {
                    np++;
                }
                if(a*p[k]->x + b*p[k]->y -c >0)
                {
                    nn++;
                }
            }
            if(nn==0 || np==0)
            {
                cout<<p[i]->x<<" "<<p[i]->y<<endl;
                cout<<p[j]->x<<" "<<p[j]->y<<endl;

            }

        }
    }
}
