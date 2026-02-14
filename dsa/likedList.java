package dsa;

import java.util.*;
class node{
    public int data;
    node n1;
    node(int data)
    {
        this.data=data;
        n1=null;
    }
    node(int data,node n)
    {
        this.data=data;
        n1=n;
    }
}

public interface likedList {

    public static void main(String args[])
    {
        int arr[]={1,2,3,4,5};
        node head=new node(arr[0]);


    }
    
}
