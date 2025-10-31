package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.y;
import com.google.android.gms.common.api.a;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* compiled from: FloatArrayList.java */
/* loaded from: classes.dex */
public final class u extends c<Float> implements RandomAccess, x0 {

    /* renamed from: b, reason: collision with root package name */
    public float[] f3231b;

    /* renamed from: c, reason: collision with root package name */
    public int f3232c;

    static {
        new u(new float[0], 0).f3089a = false;
    }

    public u() {
        this(new float[10], 0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        float floatValue = ((Float) obj).floatValue();
        a();
        if (i10 >= 0 && i10 <= (i11 = this.f3232c)) {
            float[] fArr = this.f3231b;
            if (i11 < fArr.length) {
                System.arraycopy(fArr, i10, fArr, i10 + 1, i11 - i10);
            } else {
                float[] fArr2 = new float[a2.p.a(i11, 3, 2, 1)];
                System.arraycopy(fArr, 0, fArr2, 0, i10);
                System.arraycopy(this.f3231b, i10, fArr2, i10 + 1, this.f3232c - i10);
                this.f3231b = fArr2;
            }
            this.f3231b[i10] = floatValue;
            this.f3232c++;
            ((AbstractList) this).modCount++;
            return;
        }
        StringBuilder l10 = a2.p.l("Index:", i10, ", Size:");
        l10.append(this.f3232c);
        throw new IndexOutOfBoundsException(l10.toString());
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Float> collection) {
        a();
        Charset charset = y.f3241a;
        collection.getClass();
        if (!(collection instanceof u)) {
            return super.addAll(collection);
        }
        u uVar = (u) collection;
        int i10 = uVar.f3232c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f3232c;
        if (a.e.API_PRIORITY_OTHER - i11 >= i10) {
            int i12 = i11 + i10;
            float[] fArr = this.f3231b;
            if (i12 > fArr.length) {
                this.f3231b = Arrays.copyOf(fArr, i12);
            }
            System.arraycopy(uVar.f3231b, 0, this.f3231b, this.f3232c, uVar.f3232c);
            this.f3232c = i12;
            ((AbstractList) this).modCount++;
            return true;
        }
        throw new OutOfMemoryError();
    }

    @Override // androidx.datastore.preferences.protobuf.y.c
    public final y.c c(int i10) {
        if (i10 >= this.f3232c) {
            return new u(Arrays.copyOf(this.f3231b, i10), this.f3232c);
        }
        throw new IllegalArgumentException();
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return super.equals(obj);
        }
        u uVar = (u) obj;
        if (this.f3232c != uVar.f3232c) {
            return false;
        }
        float[] fArr = uVar.f3231b;
        for (int i10 = 0; i10 < this.f3232c; i10++) {
            if (Float.floatToIntBits(this.f3231b[i10]) != Float.floatToIntBits(fArr[i10])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        i(i10);
        return Float.valueOf(this.f3231b[i10]);
    }

    public final void h(float f10) {
        a();
        int i10 = this.f3232c;
        float[] fArr = this.f3231b;
        if (i10 == fArr.length) {
            float[] fArr2 = new float[a2.p.a(i10, 3, 2, 1)];
            System.arraycopy(fArr, 0, fArr2, 0, i10);
            this.f3231b = fArr2;
        }
        float[] fArr3 = this.f3231b;
        int i11 = this.f3232c;
        this.f3232c = i11 + 1;
        fArr3[i11] = f10;
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f3232c; i11++) {
            i10 = (i10 * 31) + Float.floatToIntBits(this.f3231b[i11]);
        }
        return i10;
    }

    public final void i(int i10) {
        if (i10 >= 0 && i10 < this.f3232c) {
            return;
        }
        StringBuilder l10 = a2.p.l("Index:", i10, ", Size:");
        l10.append(this.f3232c);
        throw new IndexOutOfBoundsException(l10.toString());
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        a();
        for (int i10 = 0; i10 < this.f3232c; i10++) {
            if (obj.equals(Float.valueOf(this.f3231b[i10]))) {
                float[] fArr = this.f3231b;
                System.arraycopy(fArr, i10 + 1, fArr, i10, (this.f3232c - i10) - 1);
                this.f3232c--;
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
            float[] fArr = this.f3231b;
            System.arraycopy(fArr, i11, fArr, i10, this.f3232c - i11);
            this.f3232c -= i11 - i10;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        float floatValue = ((Float) obj).floatValue();
        a();
        i(i10);
        float[] fArr = this.f3231b;
        float f10 = fArr[i10];
        fArr[i10] = floatValue;
        return Float.valueOf(f10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f3232c;
    }

    public u(float[] fArr, int i10) {
        this.f3231b = fArr;
        this.f3232c = i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        a();
        i(i10);
        float[] fArr = this.f3231b;
        float f10 = fArr[i10];
        if (i10 < this.f3232c - 1) {
            System.arraycopy(fArr, i10 + 1, fArr, i10, (r2 - i10) - 1);
        }
        this.f3232c--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(f10);
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        h(((Float) obj).floatValue());
        return true;
    }
}
