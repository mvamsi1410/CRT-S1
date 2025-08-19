#include<stdio.h>
#include<stdlib.h>
#include<stdbool.h>
typedef struct job{
	char id;
	int dead;
	int profit;
}job;
int compare(const void*a,const void*b){
	job*temp1=(job*)a;
	job*temp2=(job*)b;
	return temp2->profit-temp1->profit;
}
int min(int a,int b){
	return a>b?b:a;
}
printJob(job a[],int n){
	qsort(a,n,sizeof(job),compare);
	int res[n],i,j;
	bool slot[n];
	for(i=0;i<n;i++)
		slot[i]=false;
	for(i=0;i<n;i++){
		for(j=min(n,a[i].dead)-1;j>=0;j--){
			if(slot[j]==false){
				slot[j]=true;
				res[j]=i;
				break;
			}
		}
	}
	for(i=0;i<n;i++){
		if(slot[i]){
			printf("%c",a[res[i]].id);
		}
	}
}
int main(){
	job a[]={{'a',2,100},{'b',1,19},{'c',2,27},{'d',1,25},{'e',3,15}};
	int n=sizeof(a)/sizeof(a[0]);
	printf("following maximum profit jobs sequince");
	printJob(a,n);
}