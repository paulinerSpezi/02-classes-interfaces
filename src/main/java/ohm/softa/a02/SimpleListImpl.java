package ohm.softa.a02;

import java.util.Iterator;

/**
 * @author Peter Kurfer
 * Created on 10/6/17.
 */
public class SimpleListImpl implements SimpleList, Iterable {

    private Element first;

    @Override
    public void add(Object o) {
        if (first == null) {
            first = new Element(o);
        }
        else
        {
            Element e = first;
            while (e.next != null){
                e = e.next;
            }
            e.next = new Element(o);
        }
    }

    @Override
    public int size() {
        int counter = 0;
        Element e = first;
        while (e != null){
            counter++;
            e = e.next;
        }
        return counter;
    }

    @Override
    public SimpleList filter(SimpleFilter filter) {
        SimpleListImpl out = new SimpleListImpl();
        Element e = first;
        while (e != null){
            if (filter.include(e.object)){
            out.add(e.object);}
            e = e.next;
        }
        return out;
    }

    @Override
    public Iterator iterator() {
        return new Iterator() {
            private Element current = first;

            @Override
            public boolean hasNext() {
                return current != null;
            }

            @Override
            public Object next() {
                Object data = current.object;
                current = current.next;
                return data;
            }
        };
    }

    static class Element {
        Object object;
        Element next;

        Element(Object o){
            object = o;
        }
    }
}