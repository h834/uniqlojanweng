package androidx.media3.common;

import android.util.SparseBooleanArray;

/* compiled from: FlagSet.java */
/* loaded from: classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final SparseBooleanArray f3937a;

    /* compiled from: FlagSet.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final SparseBooleanArray f3938a = new SparseBooleanArray();

        /* renamed from: b, reason: collision with root package name */
        public boolean f3939b;

        public final void a(int i10) {
            ac.g.i(!this.f3939b);
            this.f3938a.append(i10, true);
        }

        public final h b() {
            ac.g.i(!this.f3939b);
            this.f3939b = true;
            return new h(this.f3938a);
        }
    }

    public h(SparseBooleanArray sparseBooleanArray) {
        this.f3937a = sparseBooleanArray;
    }

    public final int a(int i10) {
        ac.g.e(i10, b());
        return this.f3937a.keyAt(i10);
    }

    public final int b() {
        return this.f3937a.size();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        if (d2.y.f11361a < 24) {
            if (b() != hVar.b()) {
                return false;
            }
            for (int i10 = 0; i10 < b(); i10++) {
                if (a(i10) != hVar.a(i10)) {
                    return false;
                }
            }
            return true;
        }
        return this.f3937a.equals(hVar.f3937a);
    }

    public final int hashCode() {
        if (d2.y.f11361a < 24) {
            int b9 = b();
            for (int i10 = 0; i10 < b(); i10++) {
                b9 = (b9 * 31) + a(i10);
            }
            return b9;
        }
        return this.f3937a.hashCode();
    }
}
