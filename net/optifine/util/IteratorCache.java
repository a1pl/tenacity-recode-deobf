package net.optifine.util;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;

public class IteratorCache {
    private static Deque<IteratorCache.IteratorReusable<Object>> dequeIterators = new ArrayDeque<>();

    public static Iterator<Object> getReadOnly(List par0) {
        synchronized (dequeIterators) {
            IteratorCache.IteratorReusable var2 = dequeIterators.pollFirst();
            if (var2 == null) {
                var2 = new IteratorCache.IteratorReadOnly();
            }

            var2.setList(par0);
            return var2;
        }
    }

    private static void finished(IteratorCache.IteratorReusable<Object> par0) {
        synchronized (dequeIterators) {
            if (dequeIterators.size() <= 1000) {
                par0.setList(null);
                dequeIterators.addLast(par0);
            }
        }
    }

    static {
        for (int var0 = 0; var0 < 1000; var0++) {
            IteratorCache.IteratorReadOnly var1 = new IteratorCache.IteratorReadOnly();
            dequeIterators.add(var1);
        }
    }

    public static class IteratorReadOnly implements IteratorCache.IteratorReusable<Object> {
        private List<Object> list;
        private int index;
        private boolean hasNext;

        @Override
        public void setList(List<Object> par0) {
            if (this.hasNext) {
                throw new RuntimeException("Iterator still used, oldList: " + this.list + ", newList: " + par0);
            }

            this.list = par0;
            this.index = 0;
            this.hasNext = par0 != null && this.index < par0.size();
        }

        @Override
        public Object next() {
            if (!this.hasNext) {
                return null;
            }

            Object var1 = this.list.get(this.index);
            this.index++;
            this.hasNext = this.index < this.list.size();
            return var1;
        }

        @Override
        public boolean hasNext() {
            if (!this.hasNext) {
                IteratorCache.finished(this);
                return false;
            } else {
                return this.hasNext;
            }
        }

        @Override
        public void remove() {
            throw new UnsupportedOperationException("remove");
        }
    }

    public interface IteratorReusable<E> extends Iterator<E> {
        void setList(List<E> par0);
    }
}
