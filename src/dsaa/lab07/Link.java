package dsaa.lab07;

public class Link implements Comparable<Link> {
    public String ref;
    public int weight;

    public Link(String ref) {
        this.ref = ref;
        weight = 1;
    }

    public Link(String ref, int weight) {
        this.ref = ref;
        this.weight = weight;
    }

    @Override
    public boolean equals(Object obj) {
        // TODO
        if (this == obj)
            return true;
        if (!(obj instanceof Link))
            return false;
        Link other = (Link) obj;
        return this.ref.equals(other.ref);
    }

    @Override
    public String toString() {
        return ref + "(" + weight + ")";
    }
    // this in referans değeriyle anotherın referans değerini kıyaslıyor eğer this önce
    // geliyorsa alfabetik olarak negatif
    @Override
    public int compareTo(Link another) {
        // TODO
        return this.ref.compareTo(another.ref);
    }
}
