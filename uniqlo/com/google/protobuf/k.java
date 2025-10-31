package com.google.protobuf;

import com.google.android.gms.common.api.a;
import com.google.protobuf.w;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* compiled from: DoubleArrayList.java */
/* loaded from: classes2.dex */
public final class k extends c<Double> implements RandomAccess, w0 {

    /* renamed from: b, reason: collision with root package name */
    public double[] f10423b;

    /* renamed from: c, reason: collision with root package name */
    public int f10424c;

    static {
        new k(new double[0], 0, false);
    }

    public k() {
        this(new double[10], 0, true);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        double doubleValue = ((Double) obj).doubleValue();
        a();
        if (i10 >= 0 && i10 <= (i11 = this.f10424c)) {
            double[] dArr = this.f10423b;
            if (i11 < dArr.length) {
                System.arraycopy(dArr, i10, dArr, i10 + 1, i11 - i10);
            } else {
                double[] dArr2 = new double[a2.p.a(i11, 3, 2, 1)];
                System.arraycopy(dArr, 0, dArr2, 0, i10);
                System.arraycopy(this.f10423b, i10, dArr2, i10 + 1, this.f10424c - i10);
                this.f10423b = dArr2;
            }
            this.f10423b[i10] = doubleValue;
            this.f10424c++;
            ((AbstractList) this).modCount++;
            return;
        }
        StringBuilder l10 = a2.p.l("Index:", i10, ", Size:");
        l10.append(this.f10424c);
        throw new IndexOutOfBoundsException(l10.toString());
    }

    @Override // com.google.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Double> collection) {
        a();
        Charset charset = w.f10490a;
        collection.getClass();
        if (!(collection instanceof k)) {
            return super.addAll(collection);
        }
        k kVar = (k) collection;
        int i10 = kVar.f10424c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f10424c;
        if (a.e.API_PRIORITY_OTHER - i11 >= i10) {
            int i12 = i11 + i10;
            double[] dArr = this.f10423b;
            if (i12 > dArr.length) {
                this.f10423b = Arrays.copyOf(dArr, i12);
            }
            System.arraycopy(kVar.f10423b, 0, this.f10423b, this.f10424c, kVar.f10424c);
            this.f10424c = i12;
            ((AbstractList) this).modCount++;
            return true;
        }
        throw new OutOfMemoryError();
    }

    @Override // com.google.protobuf.w.e
    public final w.e c(int i10) {
        if (i10 >= this.f10424c) {
            return new k(Arrays.copyOf(this.f10423b, i10), this.f10424c, true);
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
        if (!(obj instanceof k)) {
            return super.equals(obj);
        }
        k kVar = (k) obj;
        if (this.f10424c != kVar.f10424c) {
            return false;
        }
        double[] dArr = kVar.f10423b;
        for (int i10 = 0; i10 < this.f10424c; i10++) {
            if (Double.doubleToLongBits(this.f10423b[i10]) != Double.doubleToLongBits(dArr[i10])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        i(i10);
        return Double.valueOf(this.f10423b[i10]);
    }

    public final void h(double d5) {
        a();
        int i10 = this.f10424c;
        double[] dArr = this.f10423b;
        if (i10 == dArr.length) {
            double[] dArr2 = new double[a2.p.a(i10, 3, 2, 1)];
            System.arraycopy(dArr, 0, dArr2, 0, i10);
            this.f10423b = dArr2;
        }
        double[] dArr3 = this.f10423b;
        int i11 = this.f10424c;
        this.f10424c = i11 + 1;
        dArr3[i11] = d5;
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f10424c; i11++) {
            i10 = (i10 * 31) + w.a(Double.doubleToLongBits(this.f10423b[i11]));
        }
        return i10;
    }

    public final void i(int i10) {
        if (i10 >= 0 && i10 < this.f10424c) {
            return;
        }
        StringBuilder l10 = a2.p.l("Index:", i10, ", Size:");
        l10.append(this.f10424c);
        throw new IndexOutOfBoundsException(l10.toString());
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Double)) {
            return -1;
        }
        double doubleValue = ((Double) obj).doubleValue();
        int i10 = this.f10424c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f10423b[i11] == doubleValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        a();
        i(i10);
        double[] dArr = this.f10423b;
        double d5 = dArr[i10];
        if (i10 < this.f10424c - 1) {
            System.arraycopy(dArr, i10 + 1, dArr, i10, (r3 - i10) - 1);
        }
        this.f10424c--;
        ((AbstractList) this).modCount++;
        return Double.valueOf(d5);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        a();
        if (i11 >= i10) {
            double[] dArr = this.f10423b;
            System.arraycopy(dArr, i11, dArr, i10, this.f10424c - i11);
            this.f10424c -= i11 - i10;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        double doubleValue = ((Double) obj).doubleValue();
        a();
        i(i10);
        double[] dArr = this.f10423b;
        double d5 = dArr[i10];
        dArr[i10] = doubleValue;
        return Double.valueOf(d5);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f10424c;
    }

    public k(double[] dArr, int i10, boolean z10) {
        super(z10);
        this.f10423b = dArr;
        this.f10424c = i10;
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        h(((Double) obj).doubleValue());
        return true;
    }
}
