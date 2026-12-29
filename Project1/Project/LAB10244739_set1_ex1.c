#include <stdio.h>
#include <stdlib.h>

struct list{
	int value;
	struct list *next;
};

struct list *insertNodeListBeg(int v, struct list *head) {          /*Inserting node at the beginning of the list*/
	struct list *node;
    node=(struct list *)malloc(sizeof(struct list));
	node->value=v;
	node->next=head;
	return node;
}

void printList(struct list *l){             /*Printing the values of the list*/
	if(l==NULL)
        return;
	printf("%d", l->value);
	printList(l->next);
}

void deleteNode(struct list *current){            /*Deleting the node pointed by current->next*/
    struct list *p=current->next;
    current->next=p->next;
    free(p);
}

struct list *removeDupl_and_PushBack(struct list *head, int n){
    struct list *current=head, *prev, *ptr;
    if(head==NULL)                                                   /*Checking for empty list*/
    {
        printf("The list is empty.\n");
        return head;
    }
    while(current!=NULL&&current->value!=n)
    {
        prev=current;
        current=current->next;
    }
    if(current!=NULL)
    {
        ptr=current;                             /*Securing the first node found*/
        while(current->next!=NULL)
        {
            if(current->next->value==n)          /*Deleting the nodes found after the first*/
                deleteNode(current);
            else
                current=current->next;
        }
        if(ptr->next==NULL)
        {
            printf("The node with value %d is already at the end of the list.\n", n);
        }
        else if(ptr==head)
        {
            head=head->next;
            current->next=ptr;                            /*Moving the first node found at the end of the list*/
            ptr->next=NULL;
        }
        else
        {
            prev->next=ptr->next;
            current->next=ptr;
            ptr->next=NULL;
        }
    }
    else
    {
        printf("The value %d wasn't found.\n", n);
    }
    return head;
}

int main()
{
    struct list *head=NULL;
    int N, i, v, n;
    printf("Please enter the number of nodes your list will have:\n");
    scanf("%d", &N);
    for(i=1; i<=N; i++)                                                    /*Saving the values-given by the user-at the list*/
    {
        printf("Please enter the value of node %d:\n", i);
        scanf("%d", &v);
        head=insertNodeListBeg(v, head);
    }
    printf("The list is:\n");
    printList(head);
    printf("\nPlease enter the value you would like to search:\n");
    scanf("%d", &n);
    head=removeDupl_and_PushBack(head, n);
    printf("The list is now:\n");
    printList(head);
    return 0;
}
