package a0;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import y.g;

/* compiled from: ConstraintAnchor.java */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: b, reason: collision with root package name */
    public int f25b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f26c;

    /* renamed from: d, reason: collision with root package name */
    public final g f27d;

    /* renamed from: e, reason: collision with root package name */
    public final b f28e;

    /* renamed from: f, reason: collision with root package name */
    public e f29f;

    /* renamed from: i, reason: collision with root package name */
    public y.g f31i;

    /* renamed from: a, reason: collision with root package name */
    public HashSet<e> f24a = null;

    /* renamed from: g, reason: collision with root package name */
    public int f30g = 0;
    public int h = Integer.MIN_VALUE;

    /* compiled from: ConstraintAnchor.java */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f32a;

        static {
            int[] iArr = new int[b.values().length];
            f32a = iArr;
            try {
                iArr[b.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f32a[b.LEFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f32a[b.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f32a[b.TOP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f32a[b.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f32a[b.BASELINE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f32a[b.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f32a[b.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f32a[b.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    /* compiled from: ConstraintAnchor.java */
    /* loaded from: classes.dex */
    public enum b {
        NONE,
        LEFT,
        TOP,
        RIGHT,
        BOTTOM,
        BASELINE,
        CENTER,
        CENTER_X,
        CENTER_Y
    }

    public e(g gVar, b bVar) {
        this.f27d = gVar;
        this.f28e = bVar;
    }

    public final void a(e eVar, int i10) {
        b(eVar, i10, Integer.MIN_VALUE, false);
    }

    public final boolean b(e eVar, int i10, int i11, boolean z10) {
        if (eVar == null) {
            j();
            return true;
        }
        if (!z10 && !i(eVar)) {
            return false;
        }
        this.f29f = eVar;
        if (eVar.f24a == null) {
            eVar.f24a = new HashSet<>();
        }
        HashSet<e> hashSet = this.f29f.f24a;
        if (hashSet != null) {
            hashSet.add(this);
        }
        this.f30g = i10;
        this.h = i11;
        return true;
    }

    public final void c(int i10, b0.o oVar, ArrayList arrayList) {
        HashSet<e> hashSet = this.f24a;
        if (hashSet != null) {
            Iterator<e> it = hashSet.iterator();
            while (it.hasNext()) {
                b0.i.a(it.next().f27d, i10, arrayList, oVar);
            }
        }
    }

    public final int d() {
        if (!this.f26c) {
            return 0;
        }
        return this.f25b;
    }

    public final int e() {
        e eVar;
        if (this.f27d.f49j0 == 8) {
            return 0;
        }
        int i10 = this.h;
        if (i10 != Integer.MIN_VALUE && (eVar = this.f29f) != null && eVar.f27d.f49j0 == 8) {
            return i10;
        }
        return this.f30g;
    }

    public final e f() {
        int[] iArr = a.f32a;
        b bVar = this.f28e;
        int i10 = iArr[bVar.ordinal()];
        g gVar = this.f27d;
        switch (i10) {
            case 1:
            case 6:
            case 7:
            case 8:
            case 9:
                return null;
            case 2:
                return gVar.M;
            case 3:
                return gVar.K;
            case 4:
                return gVar.N;
            case 5:
                return gVar.L;
            default:
                throw new AssertionError(bVar.name());
        }
    }

    public final boolean g() {
        HashSet<e> hashSet = this.f24a;
        if (hashSet == null) {
            return false;
        }
        Iterator<e> it = hashSet.iterator();
        while (it.hasNext()) {
            if (it.next().f().h()) {
                return true;
            }
        }
        return false;
    }

    public final boolean h() {
        if (this.f29f != null) {
            return true;
        }
        return false;
    }

    public final boolean i(e eVar) {
        boolean z10;
        boolean z11;
        boolean z12 = false;
        if (eVar == null) {
            return false;
        }
        b bVar = this.f28e;
        g gVar = eVar.f27d;
        b bVar2 = eVar.f28e;
        if (bVar2 == bVar) {
            if (bVar == b.BASELINE && (!gVar.F || !this.f27d.F)) {
                return false;
            }
            return true;
        }
        switch (a.f32a[bVar.ordinal()]) {
            case 1:
                if (bVar2 == b.BASELINE || bVar2 == b.CENTER_X || bVar2 == b.CENTER_Y) {
                    return false;
                }
                return true;
            case 2:
            case 3:
                if (bVar2 != b.LEFT && bVar2 != b.RIGHT) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (gVar instanceof j) {
                    if (z10 || bVar2 == b.CENTER_X) {
                        z12 = true;
                    }
                    return z12;
                }
                return z10;
            case 4:
            case 5:
                if (bVar2 != b.TOP && bVar2 != b.BOTTOM) {
                    z11 = false;
                } else {
                    z11 = true;
                }
                if (gVar instanceof j) {
                    if (z11 || bVar2 == b.CENTER_Y) {
                        z12 = true;
                    }
                    return z12;
                }
                return z11;
            case 6:
                if (bVar2 == b.LEFT || bVar2 == b.RIGHT) {
                    return false;
                }
                return true;
            case 7:
            case 8:
            case 9:
                return false;
            default:
                throw new AssertionError(bVar.name());
        }
    }

    public final void j() {
        HashSet<e> hashSet;
        e eVar = this.f29f;
        if (eVar != null && (hashSet = eVar.f24a) != null) {
            hashSet.remove(this);
            if (this.f29f.f24a.size() == 0) {
                this.f29f.f24a = null;
            }
        }
        this.f24a = null;
        this.f29f = null;
        this.f30g = 0;
        this.h = Integer.MIN_VALUE;
        this.f26c = false;
        this.f25b = 0;
    }

    public final void k() {
        y.g gVar = this.f31i;
        if (gVar == null) {
            this.f31i = new y.g(g.a.UNRESTRICTED);
        } else {
            gVar.h();
        }
    }

    public final void l(int i10) {
        this.f25b = i10;
        this.f26c = true;
    }

    public final String toString() {
        return this.f27d.f51k0 + ":" + this.f28e.toString();
    }
}
