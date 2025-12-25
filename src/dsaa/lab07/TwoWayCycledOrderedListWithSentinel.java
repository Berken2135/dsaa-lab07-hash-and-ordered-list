package dsaa.lab07;

import java.util.Iterator;
import java.util.ListIterator;
import java.util.NoSuchElementException;

public class TwoWayCycledOrderedListWithSentinel<E extends Comparable<E>> implements IList<E> {
    private class Element {
        E object;
        Element next, prev;

        public Element(E e) {
            // TODO

            this.object = e;
        }

        public Element(E e, Element next, Element prev) {
            // TODO
            this.object = e;
            this.next = next;
            this.prev = prev;
        }

        public void addAfter(Element elem) {
            // TODO
            elem.next = this.next;
            elem.prev = this;
            this.next.prev = elem;
            this.next = elem;
        }

        public void remove() {
            // TODO
            this.prev.next = this.next;
            this.next.prev = this.prev;
        }
    }

    Element sentinel;
    int size;
    // boş bir liste oluşturuyoruz burda
    public TwoWayCycledOrderedListWithSentinel() {
        // TODO
        sentinel = new Element(null);
        sentinel.next = sentinel;
        sentinel.prev = sentinel;
        size = 0;
    }
    //compareto curr ve e yi kıyaslıyor curren e den büyükse pozitif eşitxse sıfır küçüğkse neg değ döndürüyor
    @Override
    public boolean add(E e) {
        // TODO
        Element newElem = new Element(e);
        Element curr = sentinel.next;
        while (curr != sentinel && curr.object.compareTo(e) < 0) {
            curr = curr.next;
        }
        curr.prev.addAfter(newElem);
        size++;
        return true;
    }

    @Override
    public void add(int index, E element) throws NoSuchElementException {
        // TODO
        if (index < 0 || index > size)
            throw new NoSuchElementException();
        Element newElem = new Element(element);
        Element curr = (index == size) ? sentinel : getElement(index);
        curr.prev.addAfter(newElem);
        size++;
    }
    //indexine göre seçiyor seçtiği node da döndürüyor
    private Element getElement(int index) {
        // TODO

        if (index < 0 || index >= size)
            throw new NoSuchElementException();
        Element curr = sentinel.next;
        for (int i = 0; i < index; i++)
            curr = curr.next;
        return curr;
    }
    //değerine göre seçiyor seçtiği node da döndürüyor
    private Element getElementByValue(E obj) {
        // TODO
        Element curr = sentinel.next;
        while (curr != sentinel) {
            if (curr.object.equals(obj))
                return curr;
            curr = curr.next;
        }
        return null;
    }

    @Override
    public void clear() {
        // TODO
        sentinel.next = sentinel;
        sentinel.prev = sentinel;
        size = 0;
    }

    @Override
    public boolean contains(E element) {
        // TODO
        return getElementByValue(element) != null;
    }

    @Override
    public E get(int index) throws NoSuchElementException {
        // TODO
        return getElement(index).object;
    }

    @Override
    public E set(int index, E element) throws NoSuchElementException {
        Element elem = getElement(index);
        E old = elem.object;
        elem.object = element;
        return old;
    }
    // verdiği değere göre indexini döndür
    @Override
    public int indexOf(E element) {
        // TODO
        int idx = 0;
        Element curr = sentinel.next;
        while (curr != sentinel) {
            if (curr.object.equals(element))
                return idx;
            curr = curr.next;
            idx++;
        }
        return -1;
    }
    // size ı sıfıra eşitse true döndür
    @Override
    public boolean isEmpty() {
        // TODO
        return size == 0;
    }
    //
    @Override
    public Iterator<E> iterator() {
        return new Iterator<E>() {
            Element next = sentinel.next;

            public boolean hasNext() {
                return next != sentinel;
            }

            public E next() {
                if (!hasNext())
                    throw new NoSuchElementException();
                E obj = next.object;
                next = next.next;
                return obj;
            }
        };
    }

    @Override
    public ListIterator<E> listIterator() {
        return new ListIterator<E>() {
            Element next = sentinel.next;

            public boolean hasNext() {
                return next != sentinel;
            }

            public E next() {
                if (!hasNext())
                    throw new NoSuchElementException();
                E obj = next.object;
                next = next.next;
                return obj;
            }

            public boolean hasPrevious() {
                return next.prev != sentinel;
            }

            public E previous() {
                if (!hasPrevious())
                    throw new NoSuchElementException();
                next = next.prev;
                return next.object;
            }

            public void add(E e) {
                throw new UnsupportedOperationException();
            }

            public void set(E e) {
                throw new UnsupportedOperationException();
            }

            public void remove() {
                throw new UnsupportedOperationException();
            }

            public int nextIndex() {
                throw new UnsupportedOperationException();
            }

            public int previousIndex() {
                throw new UnsupportedOperationException();
            }
        };
    }

    @Override
    public E remove(int index) {
        // TODO

        Element elem = getElement(index);
        E obj = elem.object;
        elem.remove();
        size--;
        return obj;
    }

    @Override
    public boolean remove(E e) {
        // TODO
        Element elem = getElementByValue(e);
        if (elem == null)
            return false;
        elem.remove();
        size--;
        return true;
    }

    @Override
    public int size() {
        // TODO
        return size;
    }
    // 2. bir liste demek burda 2 listeyi bir birine bağlıyoruz sıralı olarak ekler add fonksiyonu
    // sayesinde
    public void add(TwoWayCycledOrderedListWithSentinel<E> other) {
        // TODO
        for (E e : other)
            add(e);
    }

    public void removeAll(E e) {
        // TODO
        while (remove(e)) {
        }
    }
}
