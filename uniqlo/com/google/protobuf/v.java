package com.google.protobuf;

import com.google.android.gms.common.api.a;
import com.google.protobuf.w;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* compiled from: IntArrayList.java */
/* loaded from: classes2.dex */
public final class v extends c<Integer> implements w.d, RandomAccess, w0 {

    /* renamed from: d, reason: collision with root package name */
    public static final v f10487d = new v(new int[0], 0, false);

    /* renamed from: b, reason: collision with root package name */
    public int[] f10488b;

    /* renamed from: c, reason: collision with root package name */
    public int f10489c;

    public v() {
        this(new int[10], 0, true);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        int intValue = ((Integer) obj).intValue();
        a();
        if (i10 >= 0 && i10 <= (i11 = this.f10489c)) {
            int[] iArr = this.f10488b;
            if (i11 < iArr.length) {
                System.arraycopy(iArr, i10, iArr, i10 + 1, i11 - i10);
            } else {
                int[] iArr2 = new int[a2.p.a(i11, 3, 2, 1)];
                System.arraycopy(iArr, 0, iArr2, 0, i10);
                System.arraycopy(this.f10488b, i10, iArr2, i10 + 1, this.f10489c - i10);
                this.f10488b = iArr2;
            }
            this.f10488b[i10] = intValue;
            this.f10489c++;
            ((AbstractList) this).modCount++;
            return;
        }
        StringBuilder l10 = a2.p.l("Index:", i10, ", Size:");
        l10.append(this.f10489c);
        throw new IndexOutOfBoundsException(l10.toString());
    }

    @Override // com.google.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Integer> collection) {
        a();
        Charset charset = w.f10490a;
        collection.getClass();
        if (!(collection instanceof v)) {
            return super.addAll(collection);
        }
        v vVar = (v) collection;
        int i10 = vVar.f10489c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f10489c;
        if (a.e.API_PRIORITY_OTHER - i11 >= i10) {
            int i12 = i11 + i10;
            int[] iArr = this.f10488b;
            if (i12 > iArr.length) {
                this.f10488b = Arrays.copyOf(iArr, i12);
            }
            System.arraycopy(vVar.f10488b, 0, this.f10488b, this.f10489c, vVar.f10489c);
            this.f10489c = i12;
            ((AbstractList) this).modCount++;
            return true;
        }
        throw new OutOfMemoryError();
    }

    @Override // com.google.protobuf.w.e
    public final w.e<Integer> c(int i10) {
        if (i10 >= this.f10489c) {
            return new v(Arrays.copyOf(this.f10488b, i10), this.f10489c, true);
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
        if (!(obj instanceof v)) {
            return super.equals(obj);
        }
        v vVar = (v) obj;
        if (this.f10489c != vVar.f10489c) {
            return false;
        }
        int[] iArr = vVar.f10488b;
        for (int i10 = 0; i10 < this.f10489c; i10++) {
            if (this.f10488b[i10] != iArr[i10]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        return Integer.valueOf(j(i10));
    }

    public final void h(int i10) {
        a();
        int i11 = this.f10489c;
        int[] iArr = this.f10488b;
        if (i11 == iArr.length) {
            int[] iArr2 = new int[a2.p.a(i11, 3, 2, 1)];
            System.arraycopy(iArr, 0, iArr2, 0, i11);
            this.f10488b = iArr2;
        }
        int[] iArr3 = this.f10488b;
        int i12 = this.f10489c;
        this.f10489c = i12 + 1;
        iArr3[i12] = i10;
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f10489c; i11++) {
            i10 = (i10 * 31) + this.f10488b[i11];
        }
        return i10;
    }

    public final void i(int i10) {
        if (i10 >= 0 && i10 < this.f10489c) {
            return;
        }
        StringBuilder l10 = a2.p.l("Index:", i10, ", Size:");
        l10.append(this.f10489c);
        throw new IndexOutOfBoundsException(l10.toString());
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int intValue = ((Integer) obj).intValue();
        int i10 = this.f10489c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f10488b[i11] == intValue) {
                return i11;
            }
        }
        return -1;
    }

    public final int j(int i10) {
        i(i10);
        return this.f10488b[i10];
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        a();
        i(i10);
        int[] iArr = this.f10488b;
        int i11 = iArr[i10];
        if (i10 < this.f10489c - 1) {
            System.arraycopy(iArr, i10 + 1, iArr, i10, (r2 - i10) - 1);
        }
        this.f10489c--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i11);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        a();
        if (i11 >= i10) {
            int[] iArr = this.f10488b;
            System.arraycopy(iArr, i11, iArr, i10, this.f10489c - i11);
            this.f10489c -= i11 - i10;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        int intValue = ((Integer) obj).intValue();
        a();
        i(i10);
        int[] iArr = this.f10488b;
        int i11 = iArr[i10];
        iArr[i10] = intValue;
        return Integer.valueOf(i11);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f10489c;
    }

    public v(int[] iArr, int i10, boolean z10) {
        super(z10);
        this.f10488b = iArr;
        this.f10489c = i10;
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        h(((Integer) obj).intValue());
        return true;
    }
}
