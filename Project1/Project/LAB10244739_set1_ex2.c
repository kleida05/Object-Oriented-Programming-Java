#include <stdio.h>
#include <stdlib.h>

struct list{
	int value;
	struct list *next;
};

void printList(struct list *l){                /*Printing the values of the list*/
	if(l==NULL)
        return;
	printf("%d", l->value);
	printList(l->next);
}

struct list *insertNodeListEnd(int v, struct list *l) {            /*Inserting node at the end of the list*/
	struct list *node;
	struct list *tmp=l;
    node=(struct list *)malloc(sizeof(struct list));
	node->value=v;
	node->next=NULL;
    if(l==NULL)
    {
        l=node;
        return l;
    }
    else
	{
		while(tmp->next!=NULL)
			tmp=tmp->next;
		tmp->next=node;
		return l;
    }
}

int checkSumOfOdds(struct list *node){
    int sum=0;
    if(node==NULL)                        /*Checking for empty list*/
        return 0;
    sum=checkSumOfOdds(node->next);
    printf("\n");
    if((node->value)*(node->value)>sum)
        printf("%d [%d] (Yes)", node->value, sum);
    else if((node->value)*(node->value)<=sum)
        printf("%d [%d] (No)", node->value, sum);
    if((node->value)%2==1)
        return((node->value)+sum);
    else
        return(sum);
}

int main()
{
    int N, i, value;
    struct list *head=NULL;
    printf("Please enter the number of nodes your list will have:\n");
    scanf("%d", &N);
    for(i=1; i<=N; i++)                                                   /*Saving the values-given by the user-at the list*/
    {
        printf("Please enter the value of node %d:\n", i);
        scanf("%d", &value);
        head=insertNodeListEnd(value, head);
    }
    printf("\n");
    printList(head);
    printf("\n");
    int x=checkSumOfOdds(head);
    return 0;
}
