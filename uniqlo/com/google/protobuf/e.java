package com.google.protobuf;

import com.google.android.gms.common.api.a;
import com.google.protobuf.w;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* compiled from: BooleanArrayList.java */
/* loaded from: classes2.dex */
public final class e extends c<Boolean> implements RandomAccess, w0 {

    /* renamed from: b, reason: collision with root package name */
    public boolean[] f10346b;

    /* renamed from: c, reason: collision with root package name */
    public int f10347c;

    static {
        new e(new boolean[0], 0, false);
    }

    public e() {
        this(new boolean[10], 0, true);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        boolean booleanValue = ((Boolean) obj).booleanValue();
        a();
        if (i10 >= 0 && i10 <= (i11 = this.f10347c)) {
            boolean[] zArr = this.f10346b;
            if (i11 < zArr.length) {
                System.arraycopy(zArr, i10, zArr, i10 + 1, i11 - i10);
            } else {
                boolean[] zArr2 = new boolean[a2.p.a(i11, 3, 2, 1)];
                System.arraycopy(zArr, 0, zArr2, 0, i10);
                System.arraycopy(this.f10346b, i10, zArr2, i10 + 1, this.f10347c - i10);
                this.f10346b = zArr2;
            }
            this.f10346b[i10] = booleanValue;
            this.f10347c++;
            ((AbstractList) this).modCount++;
            return;
        }
        StringBuilder l10 = a2.p.l("Index:", i10, ", Size:");
        l10.append(this.f10347c);
        throw new IndexOutOfBoundsException(l10.toString());
    }

    @Override // com.google.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Boolean> collection) {
        a();
        Charset charset = w.f10490a;
        collection.getClass();
        if (!(collection instanceof e)) {
            return super.addAll(collection);
        }
        e eVar = (e) collection;
        int i10 = eVar.f10347c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f10347c;
        if (a.e.API_PRIORITY_OTHER - i11 >= i10) {
            int i12 = i11 + i10;
            boolean[] zArr = this.f10346b;
            if (i12 > zArr.length) {
                this.f10346b = Arrays.copyOf(zArr, i12);
            }
            System.arraycopy(eVar.f10346b, 0, this.f10346b, this.f10347c, eVar.f10347c);
            this.f10347c = i12;
            ((AbstractList) this).modCount++;
            return true;
        }
        throw new OutOfMemoryError();
    }

    @Override // com.google.protobuf.w.e
    public final w.e c(int i10) {
        if (i10 >= this.f10347c) {
            return new e(Arrays.copyOf(this.f10346b, i10), this.f10347c, true);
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
        if (!(obj instanceof e)) {
            return super.equals(obj);
        }
        e eVar = (e) obj;
        if (this.f10347c != eVar.f10347c) {
            return false;
        }
        boolean[] zArr = eVar.f10346b;
        for (int i10 = 0; i10 < this.f10347c; i10++) {
            if (this.f10346b[i10] != zArr[i10]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        i(i10);
        return Boolean.valueOf(this.f10346b[i10]);
    }

    public final void h(boolean z10) {
        a();
        int i10 = this.f10347c;
        boolean[] zArr = this.f10346b;
        if (i10 == zArr.length) {
            boolean[] zArr2 = new boolean[a2.p.a(i10, 3, 2, 1)];
            System.arraycopy(zArr, 0, zArr2, 0, i10);
            this.f10346b = zArr2;
        }
        boolean[] zArr3 = this.f10346b;
        int i11 = this.f10347c;
        this.f10347c = i11 + 1;
        zArr3[i11] = z10;
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10;
        int i11 = 1;
        for (int i12 = 0; i12 < this.f10347c; i12++) {
            int i13 = i11 * 31;
            boolean z10 = this.f10346b[i12];
            Charset charset = w.f10490a;
            if (z10) {
                i10 = 1231;
            } else {
                i10 = 1237;
            }
            i11 = i13 + i10;
        }
        return i11;
    }

    public final void i(int i10) {
        if (i10 >= 0 && i10 < this.f10347c) {
            return;
        }
        StringBuilder l10 = a2.p.l("Index:", i10, ", Size:");
        l10.append(this.f10347c);
        throw new IndexOutOfBoundsException(l10.toString());
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Boolean)) {
            return -1;
        }
        boolean booleanValue = ((Boolean) obj).booleanValue();
        int i10 = this.f10347c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f10346b[i11] == booleanValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        a();
        i(i10);
        boolean[] zArr = this.f10346b;
        boolean z10 = zArr[i10];
        if (i10 < this.f10347c - 1) {
            System.arraycopy(zArr, i10 + 1, zArr, i10, (r2 - i10) - 1);
        }
        this.f10347c--;
        ((AbstractList) this).modCount++;
        return Boolean.valueOf(z10);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        a();
        if (i11 >= i10) {
            boolean[] zArr = this.f10346b;
            System.arraycopy(zArr, i11, zArr, i10, this.f10347c - i11);
            this.f10347c -= i11 - i10;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        boolean booleanValue = ((Boolean) obj).booleanValue();
        a();
        i(i10);
        boolean[] zArr = this.f10346b;
        boolean z10 = zArr[i10];
        zArr[i10] = booleanValue;
        return Boolean.valueOf(z10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f10347c;
    }

    public e(boolean[] zArr, int i10, boolean z10) {
        super(z10);
        this.f10346b = zArr;
        this.f10347c = i10;
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        h(((Boolean) obj).booleanValue());
        return true;
    }
}
