public class GenericsTypeOld {

    private Object t;

    public Object get() {
        return t;
    }

    public void set(Object t) {
        this.t = t;
    }

    public static void main(String args[]) {
        GenericsTypeOld type = new GenericsTypeOld();
        type.set("Java");
        String str = (String) type.get(); // type casting, error prone and can cause ClassCastException
        System.out.println("Data yang diambil: " + str);

        type.set(2026); 

        // Mencoba mengambil data sebagai String (Ini akan menyebabkan ClassCastException saat dijalankan)
        String errorText = (String) type.get(); 
        System.out.println(errorText);
    }
}