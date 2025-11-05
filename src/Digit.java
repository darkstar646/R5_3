
/*public class Digit  extends MyFrame2 {
	public void run() {
		int n=37025447;
		int m=1;
		for(int i=0; i<8; i++) {
			int d=n/m;
			System.out.println(d);
			m=m*10;
			
			if(d%9==0) {
				drawString("9",30*i+20,80,20);
			}
		}
		
		
    }
	
	public static void main(String[] args) {
        new Digit();
    }

	
}
*/


/*
public class Digit extends MyFrame2 {

    public int getDigit(int n, int k) {
        // TODO: 正の整数 n の k 桁目を数字返す(※桁 k は 1 オリジン)
    	//n=37025447;
		int m=1;
    	
        for(int i=0; i<k; i++) {
			int d=n/m;
			System.out.println(d);\
			m=m*10;
        }
			
		if(d%9==0) {
			drawString("9",30*k+20,80,20);
		}
		else if(d%8==0) {
			drawString("8",30*k+20,80,20);
		}
		else if(d%7==0) {
			drawString("7",30*k+20,80,20);
		}
		
    }

    public void run() {
       // TODO: getDigit メソッドを呼び出す
    	for(int i=0; i<8; i++) {
    		getDigit(37027447, i);
    	}
    }

    public static void main(String[] args) {
        new Digit();
    }

}
*/

/*public class Digit extends MyFrame2 {

    public int getDigit(int n, int k) {
        // TODO: 正の整数 n の k 桁目を数字返す(※桁 k は 1 オリジン)
    	//int a=1;
    	int m=n;
    	
        for(int i=0; i<k-1; i++) {
			m=m/10;
        }
			
		if(m==0) {
			return -1;
		}
		else {
			int r=m%10;
			return r;
		}
		
    }

    public void run() {
       // TODO: getDigit メソッドを呼び出す
    	for(int k=1; k<11; k++) {
    		int d=getDigit(37025447,k);
    		System.out.println(d);
    		drawString(""+d,30*k+20,80,20);
    	}
    }

    public static void main(String[] args) {
        new Digit();
    }

}
*/