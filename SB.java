class Basics{
    public static void main(String[] args){
        StringBuffer str=new StringBuffer("Hello");
        str.append(" World");
        System.out.println(str);
        str.insert(6,"Ravi ");
        System.out.println(str);
        str.replace(6,10,"Kumar");
        System.out.println(str);
        str.delete(6,12);
        System.out.println(str);
        str.reverse();
        System.out.println(str);
        System.out.println(str.length());
    }
}