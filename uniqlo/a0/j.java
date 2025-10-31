package a0;

import a0.e;
import a0.g;
import java.util.ArrayList;

/* compiled from: Guideline.java */
/* loaded from: classes.dex */
public final class j extends g {

    /* renamed from: s0, reason: collision with root package name */
    public float f103s0 = -1.0f;

    /* renamed from: t0, reason: collision with root package name */
    public int f104t0 = -1;

    /* renamed from: u0, reason: collision with root package name */
    public int f105u0 = -1;

    /* renamed from: v0, reason: collision with root package name */
    public e f106v0 = this.L;

    /* renamed from: w0, reason: collision with root package name */
    public int f107w0 = 0;

    /* renamed from: x0, reason: collision with root package name */
    public boolean f108x0;

    /* compiled from: Guideline.java */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f109a;

        static {
            int[] iArr = new int[e.b.values().length];
            f109a = iArr;
            try {
                iArr[e.b.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f109a[e.b.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f109a[e.b.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f109a[e.b.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f109a[e.b.BASELINE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f109a[e.b.CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f109a[e.b.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f109a[e.b.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f109a[e.b.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public j() {
        this.T.clear();
        this.T.add(this.f106v0);
        int length = this.S.length;
        for (int i10 = 0; i10 < length; i10++) {
            this.S[i10] = this.f106v0;
        }
    }

    @Override // a0.g
    public final boolean B() {
        return this.f108x0;
    }

    @Override // a0.g
    public final boolean C() {
        return this.f108x0;
    }

    @Override // a0.g
    public final void Q(y.d dVar, boolean z10) {
        if (this.W == null) {
            return;
        }
        e eVar = this.f106v0;
        dVar.getClass();
        int n10 = y.d.n(eVar);
        if (this.f107w0 == 1) {
            this.f36b0 = n10;
            this.f38c0 = 0;
            L(this.W.l());
            O(0);
            return;
        }
        this.f36b0 = 0;
        this.f38c0 = n10;
        O(this.W.r());
        L(0);
    }

    public final void R(int i10) {
        this.f106v0.l(i10);
        this.f108x0 = true;
    }

    public final void S(int i10) {
        if (this.f107w0 == i10) {
            return;
        }
        this.f107w0 = i10;
        ArrayList<e> arrayList = this.T;
        arrayList.clear();
        if (this.f107w0 == 1) {
            this.f106v0 = this.K;
        } else {
            this.f106v0 = this.L;
        }
        arrayList.add(this.f106v0);
        e[] eVarArr = this.S;
        int length = eVarArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            eVarArr[i11] = this.f106v0;
        }
    }

    @Override // a0.g
    public final void c(y.d dVar, boolean z10) {
        boolean z11;
        h hVar = (h) this.W;
        if (hVar == null) {
            return;
        }
        Object j10 = hVar.j(e.b.LEFT);
        Object j11 = hVar.j(e.b.RIGHT);
        g gVar = this.W;
        boolean z12 = true;
        if (gVar != null && gVar.V[0] == g.b.WRAP_CONTENT) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (this.f107w0 == 0) {
            j10 = hVar.j(e.b.TOP);
            j11 = hVar.j(e.b.BOTTOM);
            g gVar2 = this.W;
            if (gVar2 == null || gVar2.V[1] != g.b.WRAP_CONTENT) {
                z12 = false;
            }
            z11 = z12;
        }
        if (this.f108x0) {
            e eVar = this.f106v0;
            if (eVar.f26c) {
                y.g k10 = dVar.k(eVar);
                dVar.d(k10, this.f106v0.d());
                if (this.f104t0 != -1) {
                    if (z11) {
                        dVar.f(dVar.k(j11), k10, 0, 5);
                    }
                } else if (this.f105u0 != -1 && z11) {
                    y.g k11 = dVar.k(j11);
                    dVar.f(k10, dVar.k(j10), 0, 5);
                    dVar.f(k11, k10, 0, 5);
                }
                this.f108x0 = false;
                return;
            }
        }
        if (this.f104t0 != -1) {
            y.g k12 = dVar.k(this.f106v0);
            dVar.e(k12, dVar.k(j10), this.f104t0, 8);
            if (z11) {
                dVar.f(dVar.k(j11), k12, 0, 5);
                return;
            }
            return;
        }
        if (this.f105u0 != -1) {
            y.g k13 = dVar.k(this.f106v0);
            y.g k14 = dVar.k(j11);
            dVar.e(k13, k14, -this.f105u0, 8);
            if (z11) {
                dVar.f(k13, dVar.k(j10), 0, 5);
                dVar.f(k14, k13, 0, 5);
                return;
            }
            return;
        }
        if (this.f103s0 != -1.0f) {
            y.g k15 = dVar.k(this.f106v0);
            y.g k16 = dVar.k(j11);
            float f10 = this.f103s0;
            y.b l10 = dVar.l();
            l10.f36408d.j(k15, -1.0f);
            l10.f36408d.j(k16, f10);
            dVar.c(l10);
        }
    }

    @Override // a0.g
    public final boolean d() {
        return true;
    }

    @Override // a0.g
    public final e j(e.b bVar) {
        int i10 = a.f109a[bVar.ordinal()];
        if (i10 != 1 && i10 != 2) {
            if ((i10 == 3 || i10 == 4) && this.f107w0 == 0) {
                return this.f106v0;
            }
            return null;
        }
        if (this.f107w0 == 1) {
            return this.f106v0;
        }
        return null;
    }
}
