import java.util.Scanner;

class account{
     long acc_no;
     double balance;
    void input(Scanner sc){
        System.out.println("Enter account number: ");
        acc_no=sc.nextLong();
        System.out.println("Enter Balance ");
        balance=sc.nextDouble();
    }
    void disp(){
        System.out.println("Account number: "+acc_no);
        System.out.println("Balance is: "+balance);
    }
}
class person extends account{
    String name;
    long adhar_no;

    @Override
    void input(Scanner sc) {
        System.out.println("Enter Name");
        //sc.nextLine();
        name= sc.nextLine();
        System.out.println("Enter adhar Number: ");
        adhar_no=sc.nextLong();
        super.input(sc);
    }

    @Override
    void disp() {
        System.out.println("Personal Details: ");
        System.out.println("Adhar No: "+adhar_no);
        System.out.println("Name: "+name);
        super.disp();
    }
}


public class acc {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        person[] per= new person[3];
        for(int i=0;i<3;i++){
            System.out.println("Enter the details of the person: "+(i+1));
            per[i]=new person();
            per[i].input(sc);
        }
        System.out.println("Details of all persons: ");
        for(int i=0;i<3;i++){
            per[i].disp();
        }
        sc.close();
    }
}
