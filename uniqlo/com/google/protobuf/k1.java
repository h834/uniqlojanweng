package com.google.protobuf;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* compiled from: UnmodifiableLazyStringList.java */
@Deprecated
/* loaded from: classes2.dex */
public final class k1 extends AbstractList<String> implements c0, RandomAccess {

    /* renamed from: a, reason: collision with root package name */
    public final c0 f10427a;

    /* compiled from: UnmodifiableLazyStringList.java */
    /* loaded from: classes2.dex */
    public class a implements ListIterator<String> {

        /* renamed from: a, reason: collision with root package name */
        public final ListIterator<String> f10428a;

        public a(k1 k1Var, int i10) {
            this.f10428a = k1Var.f10427a.listIterator(i10);
        }

        @Override // java.util.ListIterator
        public final void add(String str) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final boolean hasNext() {
            return this.f10428a.hasNext();
        }

        @Override // java.util.ListIterator
        public final boolean hasPrevious() {
            return this.f10428a.hasPrevious();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final Object next() {
            return this.f10428a.next();
        }

        @Override // java.util.ListIterator
        public final int nextIndex() {
            return this.f10428a.nextIndex();
        }

        @Override // java.util.ListIterator
        public final String previous() {
            return this.f10428a.previous();
        }

        @Override // java.util.ListIterator
        public final int previousIndex() {
            return this.f10428a.previousIndex();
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
    /* loaded from: classes2.dex */
    public class b implements Iterator<String> {

        /* renamed from: a, reason: collision with root package name */
        public final Iterator<String> f10429a;

        public b(k1 k1Var) {
            this.f10429a = k1Var.f10427a.iterator();
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f10429a.hasNext();
        }

        @Override // java.util.Iterator
        public final String next() {
            return this.f10429a.next();
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    public k1(c0 c0Var) {
        this.f10427a = c0Var;
    }

    @Override // com.google.protobuf.c0
    public final List<?> d() {
        return this.f10427a.d();
    }

    @Override // com.google.protobuf.c0
    public final Object f(int i10) {
        return this.f10427a.f(i10);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        return (String) this.f10427a.get(i10);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator<String> iterator() {
        return new b(this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator<String> listIterator(int i10) {
        return new a(this, i10);
    }

    @Override // com.google.protobuf.c0
    public final void o(g gVar) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f10427a.size();
    }

    @Override // com.google.protobuf.c0
    public final c0 e() {
        return this;
    }
}
