package androidx.datastore.preferences.protobuf;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* compiled from: UnmodifiableLazyStringList.java */
/* loaded from: classes.dex */
public final class l1 extends AbstractList<String> implements d0, RandomAccess {

    /* renamed from: a, reason: collision with root package name */
    public final d0 f3179a;

    /* compiled from: UnmodifiableLazyStringList.java */
    /* loaded from: classes.dex */
    public class a implements ListIterator<String> {

        /* renamed from: a, reason: collision with root package name */
        public final ListIterator<String> f3180a;

        public a(l1 l1Var, int i10) {
            this.f3180a = l1Var.f3179a.listIterator(i10);
        }

        @Override // java.util.ListIterator
        public final void add(String str) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final boolean hasNext() {
            return this.f3180a.hasNext();
        }

        @Override // java.util.ListIterator
        public final boolean hasPrevious() {
            return this.f3180a.hasPrevious();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final Object next() {
            return this.f3180a.next();
        }

        @Override // java.util.ListIterator
        public final int nextIndex() {
            return this.f3180a.nextIndex();
        }

        @Override // java.util.ListIterator
        public final String previous() {
            return this.f3180a.previous();
        }

        @Override // java.util.ListIterator
        public final int previousIndex() {
            return this.f3180a.previousIndex();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator
        public final void set(String str) {
            throw new UnsupportedOperationException();
        }
    }

    /* compiled from: UnmodifiableLazyStringList.java */
    /* loaded from: classes.dex */
    public class b implements Iterator<String> {

        /* renamed from: a, reason: collision with root package name */
        public final Iterator<String> f3181a;

        public b(l1 l1Var) {
            this.f3181a = l1Var.f3179a.iterator();
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f3181a.hasNext();
        }

        @Override // java.util.Iterator
        public final String next() {
            return this.f3181a.next();
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    public l1(d0 d0Var) {
        this.f3179a = d0Var;
    }

    @Override // androidx.datastore.preferences.protobuf.d0
    public final List<?> d() {
        return this.f3179a.d();
    }

    @Override // androidx.datastore.preferences.protobuf.d0
    public final Object f(int i10) {
        return this.f3179a.f(i10);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        return (String) this.f3179a.get(i10);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator<String> iterator() {
        return new b(this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator<String> listIterator(int i10) {
        return new a(this, i10);
    }

    @Override // androidx.datastore.preferences.protobuf.d0
    public final void s(h hVar) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f3179a.size();
    }

    @Override // androidx.datastore.preferences.protobuf.d0
    public final d0 e() {
        return this;
    }
}
