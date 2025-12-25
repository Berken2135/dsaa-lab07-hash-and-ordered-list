package dsaa.lab07;

import java.util.ListIterator;
import java.util.Scanner;

public class Document implements IWithName {
    private static final int MODVALUE = 100000000;
    public String name;
    public TwoWayCycledOrderedListWithSentinel<Link> link;

    public Document(String name) {
        this.name = name.toLowerCase();
        link = new TwoWayCycledOrderedListWithSentinel<>();
    }

    public Document(String name, Scanner scan) {
        this.name = name.toLowerCase();
        link = new TwoWayCycledOrderedListWithSentinel<>();
        load(scan);
    }

    public void load(Scanner scan) {
        while (scan.hasNextLine()) {
            String line = scan.nextLine().trim();
            if (line.length() == 0 || line.charAt(0) == '#')
                continue;
            if (line.equalsIgnoreCase("eod"))
                break;
            if (line.startsWith("link=")) {
                String data = line.substring(5).trim();
                Link l = createLink(data);
                if (l != null)
                    link.add(l);
            }
        }
    }

    public static boolean isCorrectId(String id) {
        return id.matches("^[A-Za-z][A-Za-z0-9_]*$");
    }

    public static Link createLink(String s) {
        String id;
        int weight = 1;
        if (s.contains("(") && s.endsWith(")")) {
            int idx = s.indexOf('(');
            id = s.substring(0, idx);
            String w = s.substring(idx + 1, s.length() - 1);
            try {
                weight = Integer.parseInt(w);
            } catch (NumberFormatException e) {
                return null;
            }
        } else {
            id = s;
        }
        if (!isCorrectId(id))
            return null;
        return new Link(id, weight);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Document: ").append(name);
        if (link.size() > 0) {
            sb.append("\n");
            ListIterator<Link> iter = link.listIterator();
            boolean first = true;
            while (iter.hasNext()) {
                if (!first)
                    sb.append(" ");

                sb.append(iter.next().toString());
                first = false;
            }
        }
        return sb.toString();
    }

    public String toStringReverse() {
        StringBuilder sb = new StringBuilder();
        sb.append("Document: ").append(name);

        if (link.size() > 0) {
            sb.append("\n");
            ListIterator<Link> iter = link.listIterator();
            while (iter.hasNext())
                iter.next();
            boolean first = true;
            while (iter.hasPrevious()) {
                if (!first)
                    sb.append(" ");

                sb.append(iter.previous().toString());
                first = false;
            }
        }
        return sb.toString();

    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (!(obj instanceof Document))
            return false;
        Document other = (Document) obj;
        return this.name.equals(other.name);
    }
    // hashcode hesaplayıcısı arasındaki farkları açığa çıkarır aynı gruba koymamak için
    // ascii code 1-1 0 ve 0 da 7 ye eşit 100 çarpı 7 artı sonrakinin ascii code nu ekle 811 oluyor
    @Override
    public int hashCode() {
        int[] seq = { 7, 11, 13, 17, 19 };

        long code = name.charAt(0);

        for (int i = 1; i < name.length(); i++) {

            code = (code * seq[(i - 1) % seq.length] + name.charAt(i)) % MODVALUE;
        }
        return (int) code;
    }
}
