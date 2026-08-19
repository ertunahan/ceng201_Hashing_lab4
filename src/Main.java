public class Main {
    public static void main(String[] args) {
        int tableSize = 4;
        HashTable studentList = new HashTable(tableSize);
        studentList.set(0, "Emir", 100);
        studentList.set(1, "Tunahan", 90);
        studentList.set(2,"Nida", 80);
        studentList.set(3, "Yilmaz", 70);
        studentList.set(4, "Arin", 60);
        studentList.set(5,"Riza", 50);
        studentList.set(6, "Ramazan", 40);
        studentList.printTable();
        System.out.println(studentList.get(2));
        System.out.println(studentList.getAverageGrade());
    }
}