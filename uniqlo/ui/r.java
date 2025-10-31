package ui;

import androidx.annotation.NonNull;

/* compiled from: Size.java */
/* loaded from: classes2.dex */
public final class r implements Comparable<r> {

    /* renamed from: a, reason: collision with root package name */
    public final int f32632a;

    /* renamed from: b, reason: collision with root package name */
    public final int f32633b;

    public r(int i10, int i11) {
        this.f32632a = i10;
        this.f32633b = i11;
    }

    @Override // java.lang.Comparable
    public final int compareTo(@NonNull r rVar) {
        r rVar2 = rVar;
        int i10 = this.f32633b * this.f32632a;
        int i11 = rVar2.f32633b * rVar2.f32632a;
        if (i11 < i10) {
            return 1;
        }
        if (i11 > i10) {
            return -1;
        }
        return 0;
    }

    public final r d(r rVar) {
        int i10 = rVar.f32633b;
        int i11 = this.f32632a;
        int i12 = i11 * i10;
        int i13 = rVar.f32632a;
        int i14 = this.f32633b;
        if (i12 <= i13 * i14) {
            return new r(i13, (i14 * i13) / i11);
        }
        return new r((i11 * i10) / i14, i10);
    }

    public final r e(r rVar) {
        int i10 = rVar.f32633b;
        int i11 = this.f32632a;
        int i12 = i11 * i10;
        int i13 = rVar.f32632a;
        int i14 = this.f32633b;
        if (i12 >= i13 * i14) {
            return new r(i13, (i14 * i13) / i11);
        }
        return new r((i11 * i10) / i14, i10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || r.class != obj.getClass()) {
            return false;
        }
        r rVar = (r) obj;
        if (this.f32632a == rVar.f32632a && this.f32633b == rVar.f32633b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (this.f32632a * 31) + this.f32633b;
    }

    public final String toString() {
        return this.f32632a + "x" + this.f32633b;
    }
}
