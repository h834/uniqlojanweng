package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.y;
import com.google.android.gms.common.api.a;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* compiled from: DoubleArrayList.java */
/* loaded from: classes.dex */
public final class l extends c<Double> implements RandomAccess, x0 {

    /* renamed from: b, reason: collision with root package name */
    public double[] f3175b;

    /* renamed from: c, reason: collision with root package name */
    public int f3176c;

    static {
        new l(new double[0], 0).f3089a = false;
    }

    public l() {
        this(new double[10], 0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        double doubleValue = ((Double) obj).doubleValue();
        a();
        if (i10 >= 0 && i10 <= (i11 = this.f3176c)) {
            double[] dArr = this.f3175b;
            if (i11 < dArr.length) {
                System.arraycopy(dArr, i10, dArr, i10 + 1, i11 - i10);
            } else {
                double[] dArr2 = new double[a2.p.a(i11, 3, 2, 1)];
                System.arraycopy(dArr, 0, dArr2, 0, i10);
                System.arraycopy(this.f3175b, i10, dArr2, i10 + 1, this.f3176c - i10);
                this.f3175b = dArr2;
            }
            this.f3175b[i10] = doubleValue;
            this.f3176c++;
            ((AbstractList) this).modCount++;
            return;
        }
        StringBuilder l10 = a2.p.l("Index:", i10, ", Size:");
        l10.append(this.f3176c);
        throw new IndexOutOfBoundsException(l10.toString());
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Double> collection) {
        a();
        Charset charset = y.f3241a;
        collection.getClass();
        if (!(collection instanceof l)) {
            return super.addAll(collection);
        }
        l lVar = (l) collection;
        int i10 = lVar.f3176c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f3176c;
        if (a.e.API_PRIORITY_OTHER - i11 >= i10) {
            int i12 = i11 + i10;
            double[] dArr = this.f3175b;
            if (i12 > dArr.length) {
                this.f3175b = Arrays.copyOf(dArr, i12);
            }
            System.arraycopy(lVar.f3175b, 0, this.f3175b, this.f3176c, lVar.f3176c);
            this.f3176c = i12;
            ((AbstractList) this).modCount++;
            return true;
        }
        throw new OutOfMemoryError();
    }

    @Override // androidx.datastore.preferences.protobuf.y.c
    public final y.c c(int i10) {
        if (i10 >= this.f3176c) {
            return new l(Arrays.copyOf(this.f3175b, i10), this.f3176c);
        }
        throw new IllegalArgumentException();
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return super.equals(obj);
        }
        l lVar = (l) obj;
        if (this.f3176c != lVar.f3176c) {
            return false;
        }
        double[] dArr = lVar.f3175b;
        for (int i10 = 0; i10 < this.f3176c; i10++) {
            if (Double.doubleToLongBits(this.f3175b[i10]) != Double.doubleToLongBits(dArr[i10])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        i(i10);
        return Double.valueOf(this.f3175b[i10]);
    }

    public final void h(double d5) {
        a();
        int i10 = this.f3176c;
        double[] dArr = this.f3175b;
        if (i10 == dArr.length) {
            double[] dArr2 = new double[a2.p.a(i10, 3, 2, 1)];
            System.arraycopy(dArr, 0, dArr2, 0, i10);
            this.f3175b = dArr2;
        }
        double[] dArr3 = this.f3175b;
        int i11 = this.f3176c;
        this.f3176c = i11 + 1;
        dArr3[i11] = d5;
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f3176c; i11++) {
            i10 = (i10 * 31) + y.a(Double.doubleToLongBits(this.f3175b[i11]));
        }
        return i10;
    }

    public final void i(int i10) {
        if (i10 >= 0 && i10 < this.f3176c) {
            return;
        }
        StringBuilder l10 = a2.p.l("Index:", i10, ", Size:");
        l10.append(this.f3176c);
        throw new IndexOutOfBoundsException(l10.toString());
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        a();
        for (int i10 = 0; i10 < this.f3176c; i10++) {
            if (obj.equals(Double.valueOf(this.f3175b[i10]))) {
                double[] dArr = this.f3175b;
                System.arraycopy(dArr, i10 + 1, dArr, i10, (this.f3176c - i10) - 1);
                this.f3176c--;
                ((AbstractList) this).modCount++;
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        a();
        if (i11 >= i10) {
            double[] dArr = this.f3175b;
            System.arraycopy(dArr, i11, dArr, i10, this.f3176c - i11);
            this.f3176c -= i11 - i10;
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
        double[] dArr = this.f3175b;
        double d5 = dArr[i10];
        dArr[i10] = doubleValue;
        return Double.valueOf(d5);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f3176c;
    }

    public l(double[] dArr, int i10) {
        this.f3175b = dArr;
        this.f3176c = i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        a();
        i(i10);
        double[] dArr = this.f3175b;
        double d5 = dArr[i10];
        if (i10 < this.f3176c - 1) {
            System.arraycopy(dArr, i10 + 1, dArr, i10, (r3 - i10) - 1);
        }
        this.f3176c--;
        ((AbstractList) this).modCount++;
        return Double.valueOf(d5);
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        h(((Double) obj).doubleValue());
        return true;
    }
}
