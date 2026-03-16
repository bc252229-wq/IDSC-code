import java.util.Scanner;
public class ECG {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc= new Scanner(System.in);
		System.out.println("please enter the number of patient(number must >20)");
		int number =sc.nextInt();
		int aa=1;
		double K=number/2;
		int a=0;
		int b=0;
		int c=0;
		int d=0;
		int e=0;
		while(aa<=number) {
		System.out.println("The"+aa+"patientsitutation");
		System.out.println("Is this patient have buruga or not have input 1 not input 0");
		int choice=sc.nextInt();
		if(choice==1) {
			e++;
		}
		System.out.println("please enter the patient sex");
		String sex=sc.next();
		System.out.println("please enter the patient age");
		int age =sc.nextInt();
		System.out.println("please enter pr time by s");
		double pr =sc.nextDouble();
		System.out.println("please enter the Qt time by s");
		double qt=sc.nextDouble();
		System.out.println("please enter the Heart rate");
		int rr=sc.nextInt();
		double R=Math.sqrt(rr);
		System.out.println("______________");
		if(choice==1) {
		if(pr<0.12||pr>0.2) {
			b++;
			System.out.println("this patient have Arrhythmia");
			aa++;
			continue;
		}if(sex.equals("man")) {
			if(qt/R<0.44) {
				b++;
			System.out.println("this patient have Arrhythmia");	
			aa++;
			continue;
			}
		}
			if(sex.equals("woman")) {
				if(qt/R<0.46) {
					b++;
				System.out.println("this patient have Arrhythmia");	
				aa++;
				continue;
				}
			}
		}
		if(choice==0) {
			if(pr<0.12||pr>0.2) {
				d++;
				System.out.println("this patient have Arrhythmia");
				aa++;
				continue;
			}if(sex.equals("man")) {
				if(qt/R<0.44) {
					d++;
				System.out.println("this patient have Arrhythmia");
				aa++;
				continue;
				}
			}
				if(sex.equals("woman")) {
					if(qt/R<0.46) {
						d++;
					System.out.println("this patient have Arrhythmia");	
					aa++;
					continue;
					}
				}
		}
			aa++;
		}
		a=e-b;
		c=number-e-d;
		double result=0;
		double result1=0;
		double result2=0;
		System.out.println(a);
		System.out.println(b);
		System.out.println(c);
		System.out.println(d);
		result1=(a*d-b*c)*(a*d-b*c);
		result2=(a+b)*(c+d)*(a+c)*(b+d);
		result=result1/result2;
		System.out.print(result);
		if(result<K) {
			System.out.println("have relationship of Arrhythmia with Brugada");
			
		}else if(result2==0){
			System.out.println("have relationship of Arrhythmia with Brugada");
		}else {
			System.out.print("with out relationship");
		}
		
		

	}

	}

