package y;

import java.util.ArrayList;
import y.d;
import y.g;

/* compiled from: ArrayRow.java */
/* loaded from: classes.dex */
public class b implements d.a {

    /* renamed from: d, reason: collision with root package name */
    public a f36408d;

    /* renamed from: a, reason: collision with root package name */
    public g f36405a = null;

    /* renamed from: b, reason: collision with root package name */
    public float f36406b = 0.0f;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList<g> f36407c = new ArrayList<>();

    /* renamed from: e, reason: collision with root package name */
    public boolean f36409e = false;

    /* compiled from: ArrayRow.java */
    /* loaded from: classes.dex */
    public interface a {
        boolean a(g gVar);

        float b(g gVar, boolean z10);

        void c(g gVar, float f10, boolean z10);

        void clear();

        float d(g gVar);

        int e();

        float f(b bVar, boolean z10);

        g g(int i10);

        void h();

        float i(int i10);

        void j(g gVar, float f10);

        void k(float f10);
    }

    public b() {
    }

    @Override // y.d.a
    public g a(boolean[] zArr) {
        return f(zArr, null);
    }

    public final void b(d dVar, int i10) {
        this.f36408d.j(dVar.j(i10), 1.0f);
        this.f36408d.j(dVar.j(i10), -1.0f);
    }

    public final void c(g gVar, g gVar2, g gVar3, int i10) {
        boolean z10 = false;
        if (i10 != 0) {
            if (i10 < 0) {
                i10 *= -1;
                z10 = true;
            }
            this.f36406b = i10;
        }
        if (!z10) {
            this.f36408d.j(gVar, -1.0f);
            this.f36408d.j(gVar2, 1.0f);
            this.f36408d.j(gVar3, 1.0f);
        } else {
            this.f36408d.j(gVar, 1.0f);
            this.f36408d.j(gVar2, -1.0f);
            this.f36408d.j(gVar3, -1.0f);
        }
    }

    public final void d(g gVar, g gVar2, g gVar3, int i10) {
        boolean z10 = false;
        if (i10 != 0) {
            if (i10 < 0) {
                i10 *= -1;
                z10 = true;
            }
            this.f36406b = i10;
        }
        if (!z10) {
            this.f36408d.j(gVar, -1.0f);
            this.f36408d.j(gVar2, 1.0f);
            this.f36408d.j(gVar3, -1.0f);
        } else {
            this.f36408d.j(gVar, 1.0f);
            this.f36408d.j(gVar2, -1.0f);
            this.f36408d.j(gVar3, 1.0f);
        }
    }

    public boolean e() {
        if (this.f36405a == null && this.f36406b == 0.0f && this.f36408d.e() == 0) {
            return true;
        }
        return false;
    }

    public final g f(boolean[] zArr, g gVar) {
        g.a aVar;
        int e10 = this.f36408d.e();
        g gVar2 = null;
        float f10 = 0.0f;
        for (int i10 = 0; i10 < e10; i10++) {
            float i11 = this.f36408d.i(i10);
            if (i11 < 0.0f) {
                g g4 = this.f36408d.g(i10);
                if ((zArr == null || !zArr[g4.f36438b]) && g4 != gVar && (((aVar = g4.f36445q) == g.a.SLACK || aVar == g.a.ERROR) && i11 < f10)) {
                    f10 = i11;
                    gVar2 = g4;
                }
            }
        }
        return gVar2;
    }

    public final void g(g gVar) {
        g gVar2 = this.f36405a;
        if (gVar2 != null) {
            this.f36408d.j(gVar2, -1.0f);
            this.f36405a.f36439c = -1;
            this.f36405a = null;
        }
        float b9 = this.f36408d.b(gVar, true) * (-1.0f);
        this.f36405a = gVar;
        if (b9 == 1.0f) {
            return;
        }
        this.f36406b /= b9;
        this.f36408d.k(b9);
    }

    public final void h(d dVar, g gVar, boolean z10) {
        if (gVar != null && gVar.f36442f) {
            float d5 = this.f36408d.d(gVar);
            this.f36406b = (gVar.f36441e * d5) + this.f36406b;
            this.f36408d.b(gVar, z10);
            if (z10) {
                gVar.e(this);
            }
            if (this.f36408d.e() == 0) {
                this.f36409e = true;
                dVar.f36416a = true;
            }
        }
    }

    public void i(d dVar, b bVar, boolean z10) {
        float f10 = this.f36408d.f(bVar, z10);
        this.f36406b = (bVar.f36406b * f10) + this.f36406b;
        if (z10) {
            bVar.f36405a.e(this);
        }
        if (this.f36405a != null && this.f36408d.e() == 0) {
            this.f36409e = true;
            dVar.f36416a = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String toString() {
        String str;
        boolean z10;
        if (this.f36405a == null) {
            str = "0";
        } else {
            str = "" + this.f36405a;
        }
        String h = a0.f.h(str, " = ");
        if (this.f36406b != 0.0f) {
            StringBuilder o10 = a0.a.o(h);
            o10.append(this.f36406b);
            h = o10.toString();
            z10 = true;
        } else {
            z10 = false;
        }
        int e10 = this.f36408d.e();
        for (int i10 = 0; i10 < e10; i10++) {
            g g4 = this.f36408d.g(i10);
            if (g4 != null) {
                float i11 = this.f36408d.i(i10);
                if (i11 != 0.0f) {
                    String gVar = g4.toString();
                    if (!z10) {
                        if (i11 < 0.0f) {
                            h = a0.f.h(h, "- ");
                            i11 *= -1.0f;
                        }
                        if (i11 == 1.0f) {
                            h = a0.f.h(h, gVar);
                        } else {
                            h = h + i11 + " " + gVar;
                        }
                        z10 = true;
                    } else if (i11 > 0.0f) {
                        h = a0.f.h(h, " + ");
                        if (i11 == 1.0f) {
                        }
                        z10 = true;
                    } else {
                        h = a0.f.h(h, " - ");
                        i11 *= -1.0f;
                        if (i11 == 1.0f) {
                        }
                        z10 = true;
                    }
                }
            }
        }
        if (!z10) {
            return a0.f.h(h, "0.0");
        }
        return h;
    }

    public b(c cVar) {
        this.f36408d = new y.a(this, cVar);
    }
}
