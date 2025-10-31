package com.google.protobuf;

import com.google.android.gms.common.api.a;
import com.google.protobuf.w;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* compiled from: LongArrayList.java */
/* loaded from: classes2.dex */
public final class e0 extends c<Long> implements RandomAccess, w0 {

    /* renamed from: b, reason: collision with root package name */
    public long[] f10348b;

    /* renamed from: c, reason: collision with root package name */
    public int f10349c;

    static {
        new e0(new long[0], 0, false);
    }

    public e0() {
        this(new long[10], 0, true);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        long longValue = ((Long) obj).longValue();
        a();
        if (i10 >= 0 && i10 <= (i11 = this.f10349c)) {
            long[] jArr = this.f10348b;
            if (i11 < jArr.length) {
                System.arraycopy(jArr, i10, jArr, i10 + 1, i11 - i10);
            } else {
                long[] jArr2 = new long[a2.p.a(i11, 3, 2, 1)];
                System.arraycopy(jArr, 0, jArr2, 0, i10);
                System.arraycopy(this.f10348b, i10, jArr2, i10 + 1, this.f10349c - i10);
                this.f10348b = jArr2;
            }
            this.f10348b[i10] = longValue;
            this.f10349c++;
            ((AbstractList) this).modCount++;
            return;
        }
        StringBuilder l10 = a2.p.l("Index:", i10, ", Size:");
        l10.append(this.f10349c);
        throw new IndexOutOfBoundsException(l10.toString());
    }

    @Override // com.google.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Long> collection) {
        a();
        Charset charset = w.f10490a;
        collection.getClass();
        if (!(collection instanceof e0)) {
            return super.addAll(collection);
        }
        e0 e0Var = (e0) collection;
        int i10 = e0Var.f10349c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f10349c;
        if (a.e.API_PRIORITY_OTHER - i11 >= i10) {
            int i12 = i11 + i10;
            long[] jArr = this.f10348b;
            if (i12 > jArr.length) {
                this.f10348b = Arrays.copyOf(jArr, i12);
            }
            System.arraycopy(e0Var.f10348b, 0, this.f10348b, this.f10349c, e0Var.f10349c);
            this.f10349c = i12;
            ((AbstractList) this).modCount++;
            return true;
        }
        throw new OutOfMemoryError();
    }

    @Override // com.google.protobuf.w.e
    public final w.e c(int i10) {
        if (i10 >= this.f10349c) {
            return new e0(Arrays.copyOf(this.f10348b, i10), this.f10349c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (indexOf(obj) != -1) {
            return true;
        }
        return false;
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e0)) {
            return super.equals(obj);
        }
        e0 e0Var = (e0) obj;
        if (this.f10349c != e0Var.f10349c) {
            return false;
        }
        long[] jArr = e0Var.f10348b;
        for (int i10 = 0; i10 < this.f10349c; i10++) {
            if (this.f10348b[i10] != jArr[i10]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        i(i10);
        return Long.valueOf(this.f10348b[i10]);
    }

    public final void h(long j10) {
        a();
        int i10 = this.f10349c;
        long[] jArr = this.f10348b;
        if (i10 == jArr.length) {
            long[] jArr2 = new long[a2.p.a(i10, 3, 2, 1)];
            System.arraycopy(jArr, 0, jArr2, 0, i10);
            this.f10348b = jArr2;
        }
        long[] jArr3 = this.f10348b;
        int i11 = this.f10349c;
        this.f10349c = i11 + 1;
        jArr3[i11] = j10;
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f10349c; i11++) {
            i10 = (i10 * 31) + w.a(this.f10348b[i11]);
        }
        return i10;
    }

    public final void i(int i10) {
        if (i10 >= 0 && i10 < this.f10349c) {
            return;
        }
        StringBuilder l10 = a2.p.l("Index:", i10, ", Size:");
        l10.append(this.f10349c);
        throw new IndexOutOfBoundsException(l10.toString());
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long longValue = ((Long) obj).longValue();
        int i10 = this.f10349c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f10348b[i11] == longValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        a();
        i(i10);
        long[] jArr = this.f10348b;
        long j10 = jArr[i10];
        if (i10 < this.f10349c - 1) {
            System.arraycopy(jArr, i10 + 1, jArr, i10, (r3 - i10) - 1);
        }
        this.f10349c--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j10);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        a();
        if (i11 >= i10) {
            long[] jArr = this.f10348b;
            System.arraycopy(jArr, i11, jArr, i10, this.f10349c - i11);
            this.f10349c -= i11 - i10;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        long longValue = ((Long) obj).longValue();
        a();
        i(i10);
        long[] jArr = this.f10348b;
        long j10 = jArr[i10];
        jArr[i10] = longValue;
        return Long.valueOf(j10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f10349c;
    }

    public e0(long[] jArr, int i10, boolean z10) {
        super(z10);
        this.f10348b = jArr;
        this.f10349c = i10;
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        h(((Long) obj).longValue());
        return true;
    }
}
