#include<iostream>
using namespace std;
class node
{
  public :
  int data;
  node * next;
//   node()
//   {
//     data=0;
//     next=NULL;
//   }
  node(int x)
  {
    data=x;
    next=NULL;
  }
};

node* insert(node* head,int data)
{
    node* newnode=new node(data);
    if(head==NULL)
    {
        head=newnode;
        return head;
    }
    else
    {
        node* temp=head;
        while(temp->next!=NULL)
        {
            temp=temp->next;
        }
        temp->next=newnode;
        return head;
    }
}
void print(node* head)
{
    node* temp=head;
    while(temp!=NULL)
    {
        cout<<temp->data<<" ";
        temp=temp->next;
    }
}
 node* reverse(node* head)
{
    node* prev=NULL;
    node* current=head;
    node* nextnode;
    node* temp=head;
    while(current!=NULL)
    {
        nextnode=current->next;
        current->next=prev;
        prev=current;
        current=nextnode;
    }
    head=prev;
    return head;
   
}

int main()
{
    int n;
    cout<<"enter number of elements ";
    cin>>n;
    int data;
    node * head=NULL;
    for(int i=0;i<n;i++)
    {
        cout<<"enter element ";
        
        cin>>data;
        head=insert(head,data);
        print(head);
    }
    cout<<"reverse ";
    head=reverse(head);
    print(head);
}