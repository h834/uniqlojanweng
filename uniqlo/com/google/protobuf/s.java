package com.google.protobuf;

import com.google.android.gms.common.api.a;
import com.google.protobuf.w;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* compiled from: FloatArrayList.java */
/* loaded from: classes2.dex */
public final class s extends c<Float> implements RandomAccess, w0 {

    /* renamed from: b, reason: collision with root package name */
    public float[] f10479b;

    /* renamed from: c, reason: collision with root package name */
    public int f10480c;

    static {
        new s(new float[0], 0, false);
    }

    public s() {
        this(new float[10], 0, true);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        float floatValue = ((Float) obj).floatValue();
        a();
        if (i10 >= 0 && i10 <= (i11 = this.f10480c)) {
            float[] fArr = this.f10479b;
            if (i11 < fArr.length) {
                System.arraycopy(fArr, i10, fArr, i10 + 1, i11 - i10);
            } else {
                float[] fArr2 = new float[a2.p.a(i11, 3, 2, 1)];
                System.arraycopy(fArr, 0, fArr2, 0, i10);
                System.arraycopy(this.f10479b, i10, fArr2, i10 + 1, this.f10480c - i10);
                this.f10479b = fArr2;
            }
            this.f10479b[i10] = floatValue;
            this.f10480c++;
            ((AbstractList) this).modCount++;
            return;
        }
        StringBuilder l10 = a2.p.l("Index:", i10, ", Size:");
        l10.append(this.f10480c);
        throw new IndexOutOfBoundsException(l10.toString());
    }

    @Override // com.google.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Float> collection) {
        a();
        Charset charset = w.f10490a;
        collection.getClass();
        if (!(collection instanceof s)) {
            return super.addAll(collection);
        }
        s sVar = (s) collection;
        int i10 = sVar.f10480c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f10480c;
        if (a.e.API_PRIORITY_OTHER - i11 >= i10) {
            int i12 = i11 + i10;
            float[] fArr = this.f10479b;
            if (i12 > fArr.length) {
                this.f10479b = Arrays.copyOf(fArr, i12);
            }
            System.arraycopy(sVar.f10479b, 0, this.f10479b, this.f10480c, sVar.f10480c);
            this.f10480c = i12;
            ((AbstractList) this).modCount++;
            return true;
        }
        throw new OutOfMemoryError();
    }

    @Override // com.google.protobuf.w.e
    public final w.e c(int i10) {
        if (i10 >= this.f10480c) {
            return new s(Arrays.copyOf(this.f10479b, i10), this.f10480c, true);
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
        if (!(obj instanceof s)) {
            return super.equals(obj);
        }
        s sVar = (s) obj;
        if (this.f10480c != sVar.f10480c) {
            return false;
        }
        float[] fArr = sVar.f10479b;
        for (int i10 = 0; i10 < this.f10480c; i10++) {
            if (Float.floatToIntBits(this.f10479b[i10]) != Float.floatToIntBits(fArr[i10])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        i(i10);
        return Float.valueOf(this.f10479b[i10]);
    }

    public final void h(float f10) {
        a();
        int i10 = this.f10480c;
        float[] fArr = this.f10479b;
        if (i10 == fArr.length) {
            float[] fArr2 = new float[a2.p.a(i10, 3, 2, 1)];
            System.arraycopy(fArr, 0, fArr2, 0, i10);
            this.f10479b = fArr2;
        }
        float[] fArr3 = this.f10479b;
        int i11 = this.f10480c;
        this.f10480c = i11 + 1;
        fArr3[i11] = f10;
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f10480c; i11++) {
            i10 = (i10 * 31) + Float.floatToIntBits(this.f10479b[i11]);
        }
        return i10;
    }

    public final void i(int i10) {
        if (i10 >= 0 && i10 < this.f10480c) {
            return;
        }
        StringBuilder l10 = a2.p.l("Index:", i10, ", Size:");
        l10.append(this.f10480c);
        throw new IndexOutOfBoundsException(l10.toString());
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Float)) {
            return -1;
        }
        float floatValue = ((Float) obj).floatValue();
        int i10 = this.f10480c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f10479b[i11] == floatValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        a();
        i(i10);
        float[] fArr = this.f10479b;
        float f10 = fArr[i10];
        if (i10 < this.f10480c - 1) {
            System.arraycopy(fArr, i10 + 1, fArr, i10, (r2 - i10) - 1);
        }
        this.f10480c--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(f10);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        a();
        if (i11 >= i10) {
            float[] fArr = this.f10479b;
            System.arraycopy(fArr, i11, fArr, i10, this.f10480c - i11);
            this.f10480c -= i11 - i10;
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
        float[] fArr = this.f10479b;
        float f10 = fArr[i10];
        fArr[i10] = floatValue;
        return Float.valueOf(f10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f10480c;
    }

    public s(float[] fArr, int i10, boolean z10) {
        super(z10);
        this.f10479b = fArr;
        this.f10480c = i10;
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        h(((Float) obj).floatValue());
        return true;
    }
}
