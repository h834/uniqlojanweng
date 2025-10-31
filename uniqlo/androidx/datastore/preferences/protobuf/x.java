package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.y;
import com.google.android.gms.common.api.a;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* compiled from: IntArrayList.java */
/* loaded from: classes.dex */
public final class x extends c<Integer> implements RandomAccess, x0 {

    /* renamed from: b, reason: collision with root package name */
    public int[] f3239b;

    /* renamed from: c, reason: collision with root package name */
    public int f3240c;

    static {
        new x(new int[0], 0).f3089a = false;
    }

    public x() {
        this(new int[10], 0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        int intValue = ((Integer) obj).intValue();
        a();
        if (i10 >= 0 && i10 <= (i11 = this.f3240c)) {
            int[] iArr = this.f3239b;
            if (i11 < iArr.length) {
                System.arraycopy(iArr, i10, iArr, i10 + 1, i11 - i10);
            } else {
                int[] iArr2 = new int[a2.p.a(i11, 3, 2, 1)];
                System.arraycopy(iArr, 0, iArr2, 0, i10);
                System.arraycopy(this.f3239b, i10, iArr2, i10 + 1, this.f3240c - i10);
                this.f3239b = iArr2;
            }
            this.f3239b[i10] = intValue;
            this.f3240c++;
            ((AbstractList) this).modCount++;
            return;
        }
        StringBuilder l10 = a2.p.l("Index:", i10, ", Size:");
        l10.append(this.f3240c);
        throw new IndexOutOfBoundsException(l10.toString());
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Integer> collection) {
        a();
        Charset charset = y.f3241a;
        collection.getClass();
        if (!(collection instanceof x)) {
            return super.addAll(collection);
        }
        x xVar = (x) collection;
        int i10 = xVar.f3240c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f3240c;
        if (a.e.API_PRIORITY_OTHER - i11 >= i10) {
            int i12 = i11 + i10;
            int[] iArr = this.f3239b;
            if (i12 > iArr.length) {
                this.f3239b = Arrays.copyOf(iArr, i12);
            }
            System.arraycopy(xVar.f3239b, 0, this.f3239b, this.f3240c, xVar.f3240c);
            this.f3240c = i12;
            ((AbstractList) this).modCount++;
            return true;
        }
        throw new OutOfMemoryError();
    }

    @Override // androidx.datastore.preferences.protobuf.y.c
    public final y.c c(int i10) {
        if (i10 >= this.f3240c) {
            return new x(Arrays.copyOf(this.f3239b, i10), this.f3240c);
        }
        throw new IllegalArgumentException();
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return super.equals(obj);
        }
        x xVar = (x) obj;
        if (this.f3240c != xVar.f3240c) {
            return false;
        }
        int[] iArr = xVar.f3239b;
        for (int i10 = 0; i10 < this.f3240c; i10++) {
            if (this.f3239b[i10] != iArr[i10]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        i(i10);
        return Integer.valueOf(this.f3239b[i10]);
    }

    public final void h(int i10) {
        a();
        int i11 = this.f3240c;
        int[] iArr = this.f3239b;
        if (i11 == iArr.length) {
            int[] iArr2 = new int[a2.p.a(i11, 3, 2, 1)];
            System.arraycopy(iArr, 0, iArr2, 0, i11);
            this.f3239b = iArr2;
        }
        int[] iArr3 = this.f3239b;
        int i12 = this.f3240c;
        this.f3240c = i12 + 1;
        iArr3[i12] = i10;
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f3240c; i11++) {
            i10 = (i10 * 31) + this.f3239b[i11];
        }
        return i10;
    }

    public final void i(int i10) {
        if (i10 >= 0 && i10 < this.f3240c) {
            return;
        }
        StringBuilder l10 = a2.p.l("Index:", i10, ", Size:");
        l10.append(this.f3240c);
        throw new IndexOutOfBoundsException(l10.toString());
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        a();
        for (int i10 = 0; i10 < this.f3240c; i10++) {
            if (obj.equals(Integer.valueOf(this.f3239b[i10]))) {
                int[] iArr = this.f3239b;
                System.arraycopy(iArr, i10 + 1, iArr, i10, (this.f3240c - i10) - 1);
                this.f3240c--;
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
            int[] iArr = this.f3239b;
            System.arraycopy(iArr, i11, iArr, i10, this.f3240c - i11);
            this.f3240c -= i11 - i10;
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
        int[] iArr = this.f3239b;
        int i11 = iArr[i10];
        iArr[i10] = intValue;
        return Integer.valueOf(i11);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f3240c;
    }

    public x(int[] iArr, int i10) {
        this.f3239b = iArr;
        this.f3240c = i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        a();
        i(i10);
        int[] iArr = this.f3239b;
        int i11 = iArr[i10];
        if (i10 < this.f3240c - 1) {
            System.arraycopy(iArr, i10 + 1, iArr, i10, (r2 - i10) - 1);
        }
        this.f3240c--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i11);
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        h(((Integer) obj).intValue());
        return true;
    }
}
