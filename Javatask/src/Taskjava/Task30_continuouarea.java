package Taskjava;

public class Task30_continuouarea {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {2,3,1,5,7,8,4};
		int area=1;
		for(int i=0;i<arr.length;i++) { 
			int count=1;
			
			for(int j=i+1;j<arr.length;j++) {
				if(arr[j]>=arr[i]) { 
					count++;
				}else {
					break;
				}
			}
			for(int k=i-1;k>0;k--) {
				if(arr[k]>=arr[i]) {
					count++;
				}else {
					break;
				}
			}	
			area=area*count;
			System.out.println(area);
			}
				
		}
	}


