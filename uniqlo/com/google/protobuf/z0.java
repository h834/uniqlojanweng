package com.google.protobuf;

import com.google.protobuf.w;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* compiled from: ProtobufArrayList.java */
/* loaded from: classes2.dex */
public final class z0<E> extends c<E> implements RandomAccess {

    /* renamed from: d, reason: collision with root package name */
    public static final z0<Object> f10497d = new z0<>(new Object[0], 0, false);

    /* renamed from: b, reason: collision with root package name */
    public E[] f10498b;

    /* renamed from: c, reason: collision with root package name */
    public int f10499c;

    public z0(E[] eArr, int i10, boolean z10) {
        super(z10);
        this.f10498b = eArr;
        this.f10499c = i10;
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(E e10) {
        a();
        int i10 = this.f10499c;
        E[] eArr = this.f10498b;
        if (i10 == eArr.length) {
            this.f10498b = (E[]) Arrays.copyOf(eArr, ((i10 * 3) / 2) + 1);
        }
        E[] eArr2 = this.f10498b;
        int i11 = this.f10499c;
        this.f10499c = i11 + 1;
        eArr2[i11] = e10;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // com.google.protobuf.w.e
    public final w.e c(int i10) {
        if (i10 >= this.f10499c) {
            return new z0(Arrays.copyOf(this.f10498b, i10), this.f10499c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final E get(int i10) {
        h(i10);
        return this.f10498b[i10];
    }

    public final void h(int i10) {
        if (i10 >= 0 && i10 < this.f10499c) {
            return;
        }
        StringBuilder l10 = a2.p.l("Index:", i10, ", Size:");
        l10.append(this.f10499c);
        throw new IndexOutOfBoundsException(l10.toString());
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.List
    public final E remove(int i10) {
        a();
        h(i10);
        E[] eArr = this.f10498b;
        E e10 = eArr[i10];
        if (i10 < this.f10499c - 1) {
            System.arraycopy(eArr, i10 + 1, eArr, i10, (r2 - i10) - 1);
        }
        this.f10499c--;
        ((AbstractList) this).modCount++;
        return e10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final E set(int i10, E e10) {
        a();
        h(i10);
        E[] eArr = this.f10498b;
        E e11 = eArr[i10];
        eArr[i10] = e10;
        ((AbstractList) this).modCount++;
        return e11;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f10499c;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, E e10) {
        int i11;
        a();
        if (i10 >= 0 && i10 <= (i11 = this.f10499c)) {
            E[] eArr = this.f10498b;
            if (i11 < eArr.length) {
                System.arraycopy(eArr, i10, eArr, i10 + 1, i11 - i10);
            } else {
                E[] eArr2 = (E[]) new Object[a2.p.a(i11, 3, 2, 1)];
                System.arraycopy(eArr, 0, eArr2, 0, i10);
                System.arraycopy(this.f10498b, i10, eArr2, i10 + 1, this.f10499c - i10);
                this.f10498b = eArr2;
            }
            this.f10498b[i10] = e10;
            this.f10499c++;
            ((AbstractList) this).modCount++;
            return;
        }
        StringBuilder l10 = a2.p.l("Index:", i10, ", Size:");
        l10.append(this.f10499c);
        throw new IndexOutOfBoundsException(l10.toString());
    }
}
