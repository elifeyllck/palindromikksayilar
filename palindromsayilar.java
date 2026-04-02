package TemelKavramlaVeDegiskenler;

	

public class palindromsayilar {

	static boolean isPalindrom(int input) {
	int tmp,terssayi=0,kalan;
	tmp=input;
	while(tmp!=0) {
	kalan = tmp%10;
	terssayi= terssayi*10 +kalan;
	tmp/=10;
	}
	if(input==terssayi) 
		return true;
		else 
		return false;
	

	}
	///121%10 = 1 , terssayi=1,121/10=12
	///12%10 =2 ,terssayi = terssayi*10 + 2=12,12/10=1
	///1%10 =1 ,terssayi= terssayi*10+ 1=121 ,1/10=0
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	System.out.println(isPalindrom(121));}

}
