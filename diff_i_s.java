package Asses_3;

class diff_i_s {

    // Instance variable
    int instanceVar = 10;

    // Static variable
    static int staticVar = 20;

    void display() {
        instanceVar++;
        staticVar++;
        System.out.println("Instance Variable: " + instanceVar);
        System.out.println("Static Variable: " + staticVar);
        System.out.println("----------------------");
    }

    public static void main(String[] args) {

        diff_i_s obj1 = new diff_i_s();
        diff_i_s obj2 = new diff_i_s();
        diff_i_s obj3 = new diff_i_s();

        System.out.println("Using Object 1");
        obj1.display();

        System.out.println("Using Object 2");
        obj2.display();
        
        System.out.println("Using Object 3");
        obj3.display();
    }
}
