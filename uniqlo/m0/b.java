package m0;

import android.graphics.Insets;
import androidx.annotation.NonNull;

/* compiled from: Insets.java */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: e, reason: collision with root package name */
    @NonNull
    public static final b f23013e = new b(0, 0, 0, 0);

    /* renamed from: a, reason: collision with root package name */
    public final int f23014a;

    /* renamed from: b, reason: collision with root package name */
    public final int f23015b;

    /* renamed from: c, reason: collision with root package name */
    public final int f23016c;

    /* renamed from: d, reason: collision with root package name */
    public final int f23017d;

    /* compiled from: Insets.java */
    /* loaded from: classes.dex */
    public static class a {
        public static Insets a(int i10, int i11, int i12, int i13) {
            Insets of2;
            of2 = Insets.of(i10, i11, i12, i13);
            return of2;
        }
    }

    public b(int i10, int i11, int i12, int i13) {
        this.f23014a = i10;
        this.f23015b = i11;
        this.f23016c = i12;
        this.f23017d = i13;
    }

    @NonNull
    public static b a(@NonNull b bVar, @NonNull b bVar2) {
        return b(Math.max(bVar.f23014a, bVar2.f23014a), Math.max(bVar.f23015b, bVar2.f23015b), Math.max(bVar.f23016c, bVar2.f23016c), Math.max(bVar.f23017d, bVar2.f23017d));
    }

    @NonNull
    public static b b(int i10, int i11, int i12, int i13) {
        if (i10 == 0 && i11 == 0 && i12 == 0 && i13 == 0) {
            return f23013e;
        }
        return new b(i10, i11, i12, i13);
    }

    @NonNull
    public static b c(@NonNull Insets insets) {
        int i10;
        int i11;
        int i12;
        int i13;
        i10 = insets.left;
        i11 = insets.top;
        i12 = insets.right;
        i13 = insets.bottom;
        return b(i10, i11, i12, i13);
    }

    @NonNull
    public final Insets d() {
        return a.a(this.f23014a, this.f23015b, this.f23016c, this.f23017d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f23017d == bVar.f23017d && this.f23014a == bVar.f23014a && this.f23016c == bVar.f23016c && this.f23015b == bVar.f23015b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (((((this.f23014a * 31) + this.f23015b) * 31) + this.f23016c) * 31) + this.f23017d;
    }

    @NonNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Insets{left=");
        sb2.append(this.f23014a);
        sb2.append(", top=");
        sb2.append(this.f23015b);
        sb2.append(", right=");
        sb2.append(this.f23016c);
        sb2.append(", bottom=");
        return androidx.activity.b.g(sb2, this.f23017d, '}');
    }
}
