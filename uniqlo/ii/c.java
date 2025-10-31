package ii;

import sh.m;

/* compiled from: FinderPattern.java */
/* loaded from: classes2.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final int f17009a;

    /* renamed from: b, reason: collision with root package name */
    public final int[] f17010b;

    /* renamed from: c, reason: collision with root package name */
    public final m[] f17011c;

    public c(int i10, int i11, int i12, int i13, int[] iArr) {
        this.f17009a = i10;
        this.f17010b = iArr;
        float f10 = i13;
        this.f17011c = new m[]{new m(i11, f10), new m(i12, f10)};
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof c) || this.f17009a != ((c) obj).f17009a) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f17009a;
    }
}
