package dsaa.lab07;

import java.util.LinkedList;
// hashtable linked listları tutan bir array linked listler orijinal datamızı tutuyor
public class HashTable {
    LinkedList<Object>[] arr;
    private final static int defaultInitSize = 8;
    private final static double defaultMaxLoadFactor = 0.7;
    //defaulinitsize:arrayın başlangıç size ı
    //defaultmaxloadfactor: %70 dolduğu zaman size ı 2 katına çıkarıtır ilerde kullanıyoruz
    //""    load factoru hesaplamak için element bölü total
    private int size;
    private final double maxLoadFactor;
    //liste ve array arasındaki farklar
    //arrayde size nı başta belirlersin size ı aşman gerektiğinde yeni sizenı tekrardan tanımlaman gerekiyor
    //listede gerek yok
    public HashTable() {
        this(defaultInitSize);
    }

    public HashTable(int size) {
        this(size, defaultMaxLoadFactor);
    }
    // kendi custom hashtable ını oluşturmanı sağlıyor
    public HashTable(int initCapacity, double maxLF) {

        arr = new LinkedList[initCapacity];

        for (int i = 0; i < initCapacity; i++) {
            arr[i] = new LinkedList<>();
        }

        this.size = 0;
        this.maxLoadFactor = maxLF;
    }
    // documentteki gibi hashcode u hesaplıyoruz negatif döndürmemesi için yeşil kısım ve total size
    // göre mode alarak index hesaplar sonra o indexi ekler
    public boolean add(Object elem) {
        int idx = (elem.hashCode() & 0x7fffffff) % arr.length;

        LinkedList<Object> bucket = arr[idx];

        for (Object o : bucket) {
            if (o.equals(elem))
                return false;
        }

        bucket.add(elem);
        size++;
        if (size > maxLoadFactor * arr.length) {
            doubleArray();
        }

        return true;
    }

    private void doubleArray() {
        LinkedList<Object>[] oldArr = arr;
        arr = new LinkedList[oldArr.length * 2];

        for (int i = 0; i < arr.length; i++) {
            arr[i] = new LinkedList<>();
        }

        size = 0;
        for (LinkedList<Object> bucket : oldArr) {
            for (Object elem : bucket) {
                add(elem);
            }
        }

    }
    // document ismini srtirnge çeviriyor
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < arr.length; i++) {
            sb.append(i).append(":");

            if (!arr[i].isEmpty()) {

                sb.append(" ");

                boolean first = true;
                for (Object elem : arr[i]) {
                    if (!first)
                        sb.append(", ");

                    IWithName x = (IWithName) elem;

                    sb.append(x.getName());
                    first = false;
                }
            }
            sb.append("\n");
        }
        return sb.toString();
    }
    // documentteki gibi hashcode u hesaplıyoruz negatif döndürmemesi için yeşil kısım ve total size
    // göre mode alarak index hesaplar sonra o indexi ekler
    public Object get(Object toFind) {
        int idx = (toFind.hashCode() & 0x7fffffff) % arr.length;

        for (Object elem : arr[idx]) {

            if (elem.equals(toFind))
                return elem;

        }
        return null;
    }
}
