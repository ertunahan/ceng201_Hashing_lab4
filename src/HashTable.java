public class HashTable {
int tableSize;
Node[] hashTable;
    // Node for the linked list in each table field (separate chaining).
    private static class Node {
        // student ID (key)
        // student name (value part 1)
        // student grade (value part 2)
        // next node in the chain
        int studentID;
        String studentName;
        double studentGrade;
        Node nextNode;

        // Constructor: by default, next is null.
        Node(int id, String name, double grade) {
            this.studentID = id;
            this.studentName = name;
            this.studentGrade = grade;
            this.nextNode = null;
        }
    }

    //private Node[] table;   // array of NODEs


    public HashTable(int tableSize) {
        this.tableSize = tableSize;
        this.hashTable = new Node[tableSize];

    }


    //Very simple hash function here
    private int hash(int id) {
        int hashVal = (id*7+23)%tableSize;
        return hashVal;
    }

    public void set(int id, String name, double grade) {
        int hash = hash(id);
        Node studentNode = new Node(id, name, grade);
        if(hashTable[hash] == null){
            hashTable[hash] = studentNode;
        }else{
            Node temp = hashTable[hash];
            hashTable[hash] = studentNode;
            hashTable[hash].nextNode = temp;
        }


    }

    public String get(int id) {
        int hash = hash(id);
        Node current = hashTable[hash];
        if(hashTable[hash] == null) {
            return null;
        }else{
            while (current != null) {
                if (current.studentID == id) {

                    return current.studentName;
                } else {
                    current = current.nextNode;
                }
            }
        }
        return null;
    }

    /*
     Utility method: print the full content of the hash table.
     This is useful to show how separate chaining works.
     */
    public void printTable() {
        System.out.println("=== Hash Table Nodes ===");
        for (int i = 0; i < hashTable.length; i++) {
            System.out.print("Table Node " + i + ": ");

            Node current = hashTable[i];
            if (current == null) {
                System.out.println("empty");
            } else {
                while (current != null) {
                    System.out.print("[ID=" + current.studentID +
                            ", Name=" + current.studentName +
                            ", Grade=" + current.studentGrade + "] -> ");
                    current = current.nextNode;
                }
                System.out.println("null");
            }
        }
        System.out.println("==========================");
    }

    /*
     Exercise :
     Compute the average grade of all students stored in the hash table.
    */
    public double getAverageGrade() {
        double total = 0;
        int counter = 0;
        for (int i = 0; i < hashTable.length; i++) {
            Node current = hashTable[i];
            while (current != null) {
                counter++;
                total += current.studentGrade;
                current = current.nextNode;
            }
        }
        if (counter == 0) {
            return 0;
        }
        return total / counter;
    }
}
