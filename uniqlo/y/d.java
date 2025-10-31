package y;

import java.util.ArrayList;
import java.util.Arrays;
import y.g;

/* compiled from: LinearSystem.java */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: p, reason: collision with root package name */
    public static boolean f36414p = false;

    /* renamed from: q, reason: collision with root package name */
    public static int f36415q = 1000;

    /* renamed from: c, reason: collision with root package name */
    public final f f36418c;

    /* renamed from: f, reason: collision with root package name */
    public b[] f36421f;

    /* renamed from: l, reason: collision with root package name */
    public final c f36426l;

    /* renamed from: o, reason: collision with root package name */
    public b f36429o;

    /* renamed from: a, reason: collision with root package name */
    public boolean f36416a = false;

    /* renamed from: b, reason: collision with root package name */
    public int f36417b = 0;

    /* renamed from: d, reason: collision with root package name */
    public int f36419d = 32;

    /* renamed from: e, reason: collision with root package name */
    public int f36420e = 32;

    /* renamed from: g, reason: collision with root package name */
    public boolean f36422g = false;
    public boolean[] h = new boolean[32];

    /* renamed from: i, reason: collision with root package name */
    public int f36423i = 1;

    /* renamed from: j, reason: collision with root package name */
    public int f36424j = 0;

    /* renamed from: k, reason: collision with root package name */
    public int f36425k = 32;

    /* renamed from: m, reason: collision with root package name */
    public g[] f36427m = new g[f36415q];

    /* renamed from: n, reason: collision with root package name */
    public int f36428n = 0;

    /* compiled from: LinearSystem.java */
    /* loaded from: classes.dex */
    public interface a {
        g a(boolean[] zArr);
    }

    public d() {
        this.f36421f = null;
        this.f36421f = new b[32];
        s();
        c cVar = new c();
        this.f36426l = cVar;
        this.f36418c = new f(cVar);
        this.f36429o = new b(cVar);
    }

    public static int n(a0.e eVar) {
        g gVar = eVar.f31i;
        if (gVar != null) {
            return (int) (gVar.f36441e + 0.5f);
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r4v0 */
    public final g a(g.a aVar) {
        e eVar = (e) this.f36426l.f36412c;
        int i10 = eVar.f36431b;
        g gVar = null;
        if (i10 > 0) {
            int i11 = i10 - 1;
            ?? r32 = eVar.f36430a;
            ?? r42 = r32[i11];
            r32[i11] = 0;
            eVar.f36431b = i11;
            gVar = r42;
        }
        g gVar2 = gVar;
        if (gVar2 == null) {
            gVar2 = new g(aVar);
            gVar2.f36445q = aVar;
        } else {
            gVar2.h();
            gVar2.f36445q = aVar;
        }
        int i12 = this.f36428n;
        int i13 = f36415q;
        if (i12 >= i13) {
            int i14 = i13 * 2;
            f36415q = i14;
            this.f36427m = (g[]) Arrays.copyOf(this.f36427m, i14);
        }
        g[] gVarArr = this.f36427m;
        int i15 = this.f36428n;
        this.f36428n = i15 + 1;
        gVarArr[i15] = gVar2;
        return gVar2;
    }

    public final void b(g gVar, g gVar2, int i10, float f10, g gVar3, g gVar4, int i11, int i12) {
        b l10 = l();
        if (gVar2 == gVar3) {
            l10.f36408d.j(gVar, 1.0f);
            l10.f36408d.j(gVar4, 1.0f);
            l10.f36408d.j(gVar2, -2.0f);
        } else if (f10 == 0.5f) {
            l10.f36408d.j(gVar, 1.0f);
            l10.f36408d.j(gVar2, -1.0f);
            l10.f36408d.j(gVar3, -1.0f);
            l10.f36408d.j(gVar4, 1.0f);
            if (i10 > 0 || i11 > 0) {
                l10.f36406b = (-i10) + i11;
            }
        } else if (f10 <= 0.0f) {
            l10.f36408d.j(gVar, -1.0f);
            l10.f36408d.j(gVar2, 1.0f);
            l10.f36406b = i10;
        } else if (f10 >= 1.0f) {
            l10.f36408d.j(gVar4, -1.0f);
            l10.f36408d.j(gVar3, 1.0f);
            l10.f36406b = -i11;
        } else {
            float f11 = 1.0f - f10;
            l10.f36408d.j(gVar, f11 * 1.0f);
            l10.f36408d.j(gVar2, f11 * (-1.0f));
            l10.f36408d.j(gVar3, (-1.0f) * f10);
            l10.f36408d.j(gVar4, 1.0f * f10);
            if (i10 > 0 || i11 > 0) {
                l10.f36406b = (i11 * f10) + ((-i10) * f11);
            }
        }
        if (i12 != 8) {
            l10.b(this, i12);
        }
        c(l10);
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x00ba, code lost:
    
        if (r4.f36448t <= 1) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00c6, code lost:
    
        r12 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00c3, code lost:
    
        if (r4.f36448t <= 1) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x00e1, code lost:
    
        if (r4.f36448t <= 1) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x00ed, code lost:
    
        r14 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x00ea, code lost:
    
        if (r4.f36448t <= 1) goto L87;
     */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01c0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01c1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(b bVar) {
        boolean z10;
        boolean z11;
        boolean z12;
        g gVar;
        g f10;
        boolean z13;
        boolean z14;
        ArrayList<g> arrayList;
        boolean z15 = true;
        if (this.f36424j + 1 >= this.f36425k || this.f36423i + 1 >= this.f36420e) {
            o();
        }
        if (!bVar.f36409e) {
            if (this.f36421f.length != 0) {
                boolean z16 = false;
                while (!z16) {
                    int e10 = bVar.f36408d.e();
                    int i10 = 0;
                    while (true) {
                        arrayList = bVar.f36407c;
                        if (i10 >= e10) {
                            break;
                        }
                        g g4 = bVar.f36408d.g(i10);
                        if (g4.f36439c != -1 || g4.f36442f) {
                            arrayList.add(g4);
                        }
                        i10++;
                    }
                    int size = arrayList.size();
                    if (size > 0) {
                        for (int i11 = 0; i11 < size; i11++) {
                            g gVar2 = arrayList.get(i11);
                            if (gVar2.f36442f) {
                                bVar.h(this, gVar2, true);
                            } else {
                                bVar.i(this, this.f36421f[gVar2.f36439c], true);
                            }
                        }
                        arrayList.clear();
                    } else {
                        z16 = true;
                    }
                }
                if (bVar.f36405a != null && bVar.f36408d.e() == 0) {
                    bVar.f36409e = true;
                    this.f36416a = true;
                }
            }
            if (bVar.e()) {
                return;
            }
            float f11 = bVar.f36406b;
            if (f11 < 0.0f) {
                bVar.f36406b = f11 * (-1.0f);
                bVar.f36408d.h();
            }
            int e11 = bVar.f36408d.e();
            float f12 = 0.0f;
            float f13 = 0.0f;
            g gVar3 = null;
            g gVar4 = null;
            boolean z17 = false;
            boolean z18 = false;
            for (int i12 = 0; i12 < e11; i12++) {
                float i13 = bVar.f36408d.i(i12);
                g g10 = bVar.f36408d.g(i12);
                if (g10.f36445q == g.a.UNRESTRICTED) {
                    if (gVar3 != null) {
                        if (f12 <= i13) {
                            if (!z17) {
                                if (g10.f36448t <= 1) {
                                    z14 = true;
                                } else {
                                    z14 = false;
                                }
                                if (!z14) {
                                }
                            }
                        }
                        z17 = true;
                    }
                    gVar3 = g10;
                    f12 = i13;
                } else if (gVar3 == null && i13 < 0.0f) {
                    if (gVar4 != null) {
                        if (f13 <= i13) {
                            if (!z18) {
                                if (g10.f36448t <= 1) {
                                    z13 = true;
                                } else {
                                    z13 = false;
                                }
                                if (!z13) {
                                }
                            }
                        }
                        z18 = true;
                    }
                    gVar4 = g10;
                    f13 = i13;
                }
            }
            if (gVar3 == null) {
                gVar3 = gVar4;
            }
            if (gVar3 == null) {
                z11 = true;
            } else {
                bVar.g(gVar3);
                z11 = false;
            }
            if (bVar.f36408d.e() == 0) {
                bVar.f36409e = true;
            }
            if (z11) {
                if (this.f36423i + 1 >= this.f36420e) {
                    o();
                }
                g a10 = a(g.a.SLACK);
                int i14 = this.f36417b + 1;
                this.f36417b = i14;
                this.f36423i++;
                a10.f36438b = i14;
                c cVar = this.f36426l;
                ((g[]) cVar.f36413d)[i14] = a10;
                bVar.f36405a = a10;
                int i15 = this.f36424j;
                h(bVar);
                if (this.f36424j == i15 + 1) {
                    b bVar2 = this.f36429o;
                    bVar2.getClass();
                    bVar2.f36405a = null;
                    bVar2.f36408d.clear();
                    for (int i16 = 0; i16 < bVar.f36408d.e(); i16++) {
                        bVar2.f36408d.c(bVar.f36408d.g(i16), bVar.f36408d.i(i16), true);
                    }
                    r(this.f36429o);
                    if (a10.f36439c == -1) {
                        if (bVar.f36405a == a10 && (f10 = bVar.f(null, a10)) != null) {
                            bVar.g(f10);
                        }
                        if (!bVar.f36409e) {
                            bVar.f36405a.j(this, bVar);
                        }
                        e eVar = (e) cVar.f36411b;
                        int i17 = eVar.f36431b;
                        Object[] objArr = eVar.f36430a;
                        if (i17 < objArr.length) {
                            objArr[i17] = bVar;
                            eVar.f36431b = i17 + 1;
                        }
                        this.f36424j--;
                    }
                    z12 = true;
                    gVar = bVar.f36405a;
                    if (gVar != null || (gVar.f36445q != g.a.UNRESTRICTED && bVar.f36406b < 0.0f)) {
                        z15 = false;
                    }
                    if (z15) {
                        return;
                    } else {
                        z10 = z12;
                    }
                }
            }
            z12 = false;
            gVar = bVar.f36405a;
            if (gVar != null) {
            }
            z15 = false;
            if (z15) {
            }
        } else {
            z10 = false;
        }
        if (!z10) {
            h(bVar);
        }
    }

    public final void d(g gVar, int i10) {
        int i11 = gVar.f36439c;
        if (i11 == -1) {
            gVar.i(this, i10);
            for (int i12 = 0; i12 < this.f36417b + 1; i12++) {
                g gVar2 = ((g[]) this.f36426l.f36413d)[i12];
            }
            return;
        }
        if (i11 != -1) {
            b bVar = this.f36421f[i11];
            if (bVar.f36409e) {
                bVar.f36406b = i10;
                return;
            }
            if (bVar.f36408d.e() == 0) {
                bVar.f36409e = true;
                bVar.f36406b = i10;
                return;
            }
            b l10 = l();
            if (i10 < 0) {
                l10.f36406b = i10 * (-1);
                l10.f36408d.j(gVar, 1.0f);
            } else {
                l10.f36406b = i10;
                l10.f36408d.j(gVar, -1.0f);
            }
            c(l10);
            return;
        }
        b l11 = l();
        l11.f36405a = gVar;
        float f10 = i10;
        gVar.f36441e = f10;
        l11.f36406b = f10;
        l11.f36409e = true;
        c(l11);
    }

    public final void e(g gVar, g gVar2, int i10, int i11) {
        if (i11 == 8 && gVar2.f36442f && gVar.f36439c == -1) {
            gVar.i(this, gVar2.f36441e + i10);
            return;
        }
        b l10 = l();
        boolean z10 = false;
        if (i10 != 0) {
            if (i10 < 0) {
                i10 *= -1;
                z10 = true;
            }
            l10.f36406b = i10;
        }
        if (!z10) {
            l10.f36408d.j(gVar, -1.0f);
            l10.f36408d.j(gVar2, 1.0f);
        } else {
            l10.f36408d.j(gVar, 1.0f);
            l10.f36408d.j(gVar2, -1.0f);
        }
        if (i11 != 8) {
            l10.b(this, i11);
        }
        c(l10);
    }

    public final void f(g gVar, g gVar2, int i10, int i11) {
        b l10 = l();
        g m4 = m();
        m4.f36440d = 0;
        l10.c(gVar, gVar2, m4, i10);
        if (i11 != 8) {
            l10.f36408d.j(j(i11), (int) (l10.f36408d.d(m4) * (-1.0f)));
        }
        c(l10);
    }

    public final void g(g gVar, g gVar2, int i10, int i11) {
        b l10 = l();
        g m4 = m();
        m4.f36440d = 0;
        l10.d(gVar, gVar2, m4, i10);
        if (i11 != 8) {
            l10.f36408d.j(j(i11), (int) (l10.f36408d.d(m4) * (-1.0f)));
        }
        c(l10);
    }

    public final void h(b bVar) {
        int i10;
        if (bVar.f36409e) {
            bVar.f36405a.i(this, bVar.f36406b);
        } else {
            b[] bVarArr = this.f36421f;
            int i11 = this.f36424j;
            bVarArr[i11] = bVar;
            g gVar = bVar.f36405a;
            gVar.f36439c = i11;
            this.f36424j = i11 + 1;
            gVar.j(this, bVar);
        }
        if (this.f36416a) {
            int i12 = 0;
            while (i12 < this.f36424j) {
                if (this.f36421f[i12] == null) {
                    System.out.println("WTF");
                }
                b bVar2 = this.f36421f[i12];
                if (bVar2 != null && bVar2.f36409e) {
                    bVar2.f36405a.i(this, bVar2.f36406b);
                    e eVar = (e) this.f36426l.f36411b;
                    int i13 = eVar.f36431b;
                    Object[] objArr = eVar.f36430a;
                    if (i13 < objArr.length) {
                        objArr[i13] = bVar2;
                        eVar.f36431b = i13 + 1;
                    }
                    this.f36421f[i12] = null;
                    int i14 = i12 + 1;
                    int i15 = i14;
                    while (true) {
                        i10 = this.f36424j;
                        if (i14 >= i10) {
                            break;
                        }
                        b[] bVarArr2 = this.f36421f;
                        int i16 = i14 - 1;
                        b bVar3 = bVarArr2[i14];
                        bVarArr2[i16] = bVar3;
                        g gVar2 = bVar3.f36405a;
                        if (gVar2.f36439c == i14) {
                            gVar2.f36439c = i16;
                        }
                        i15 = i14;
                        i14++;
                    }
                    if (i15 < i10) {
                        this.f36421f[i15] = null;
                    }
                    this.f36424j = i10 - 1;
                    i12--;
                }
                i12++;
            }
            this.f36416a = false;
        }
    }

    public final void i() {
        for (int i10 = 0; i10 < this.f36424j; i10++) {
            b bVar = this.f36421f[i10];
            bVar.f36405a.f36441e = bVar.f36406b;
        }
    }

    public final g j(int i10) {
        if (this.f36423i + 1 >= this.f36420e) {
            o();
        }
        g a10 = a(g.a.ERROR);
        int i11 = this.f36417b + 1;
        this.f36417b = i11;
        this.f36423i++;
        a10.f36438b = i11;
        a10.f36440d = i10;
        ((g[]) this.f36426l.f36413d)[i11] = a10;
        f fVar = this.f36418c;
        fVar.f36434i.f36435a = a10;
        float[] fArr = a10.f36444p;
        Arrays.fill(fArr, 0.0f);
        fArr[a10.f36440d] = 1.0f;
        fVar.j(a10);
        return a10;
    }

    public final g k(Object obj) {
        g gVar = null;
        if (obj == null) {
            return null;
        }
        if (this.f36423i + 1 >= this.f36420e) {
            o();
        }
        if (obj instanceof a0.e) {
            a0.e eVar = (a0.e) obj;
            gVar = eVar.f31i;
            if (gVar == null) {
                eVar.k();
                gVar = eVar.f31i;
            }
            int i10 = gVar.f36438b;
            c cVar = this.f36426l;
            if (i10 == -1 || i10 > this.f36417b || ((g[]) cVar.f36413d)[i10] == null) {
                if (i10 != -1) {
                    gVar.h();
                }
                int i11 = this.f36417b + 1;
                this.f36417b = i11;
                this.f36423i++;
                gVar.f36438b = i11;
                gVar.f36445q = g.a.UNRESTRICTED;
                ((g[]) cVar.f36413d)[i11] = gVar;
            }
        }
        return gVar;
    }

    public final b l() {
        Object obj;
        c cVar = this.f36426l;
        e eVar = (e) cVar.f36411b;
        int i10 = eVar.f36431b;
        if (i10 > 0) {
            int i11 = i10 - 1;
            Object[] objArr = eVar.f36430a;
            obj = objArr[i11];
            objArr[i11] = null;
            eVar.f36431b = i11;
        } else {
            obj = null;
        }
        b bVar = (b) obj;
        if (bVar == null) {
            return new b(cVar);
        }
        bVar.f36405a = null;
        bVar.f36408d.clear();
        bVar.f36406b = 0.0f;
        bVar.f36409e = false;
        return bVar;
    }

    public final g m() {
        if (this.f36423i + 1 >= this.f36420e) {
            o();
        }
        g a10 = a(g.a.SLACK);
        int i10 = this.f36417b + 1;
        this.f36417b = i10;
        this.f36423i++;
        a10.f36438b = i10;
        ((g[]) this.f36426l.f36413d)[i10] = a10;
        return a10;
    }

    public final void o() {
        int i10 = this.f36419d * 2;
        this.f36419d = i10;
        this.f36421f = (b[]) Arrays.copyOf(this.f36421f, i10);
        c cVar = this.f36426l;
        cVar.f36413d = (g[]) Arrays.copyOf((g[]) cVar.f36413d, this.f36419d);
        int i11 = this.f36419d;
        this.h = new boolean[i11];
        this.f36420e = i11;
        this.f36425k = i11;
    }

    public final void p() {
        f fVar = this.f36418c;
        if (fVar.e()) {
            i();
            return;
        }
        if (this.f36422g) {
            boolean z10 = false;
            int i10 = 0;
            while (true) {
                if (i10 < this.f36424j) {
                    if (!this.f36421f[i10].f36409e) {
                        break;
                    } else {
                        i10++;
                    }
                } else {
                    z10 = true;
                    break;
                }
            }
            if (!z10) {
                q(fVar);
                return;
            } else {
                i();
                return;
            }
        }
        q(fVar);
    }

    public final void q(f fVar) {
        float f10;
        int i10;
        boolean z10;
        int i11 = 0;
        while (true) {
            f10 = 0.0f;
            i10 = 1;
            if (i11 < this.f36424j) {
                b bVar = this.f36421f[i11];
                if (bVar.f36405a.f36445q != g.a.UNRESTRICTED && bVar.f36406b < 0.0f) {
                    z10 = true;
                    break;
                }
                i11++;
            } else {
                z10 = false;
                break;
            }
        }
        if (z10) {
            boolean z11 = false;
            int i12 = 0;
            while (!z11) {
                i12 += i10;
                float f11 = Float.MAX_VALUE;
                int i13 = -1;
                int i14 = -1;
                int i15 = 0;
                int i16 = 0;
                while (i15 < this.f36424j) {
                    b bVar2 = this.f36421f[i15];
                    if (bVar2.f36405a.f36445q != g.a.UNRESTRICTED && !bVar2.f36409e && bVar2.f36406b < f10) {
                        int e10 = bVar2.f36408d.e();
                        int i17 = 0;
                        while (i17 < e10) {
                            g g4 = bVar2.f36408d.g(i17);
                            float d5 = bVar2.f36408d.d(g4);
                            if (d5 > f10) {
                                for (int i18 = 0; i18 < 9; i18++) {
                                    float f12 = g4.f36443i[i18] / d5;
                                    if ((f12 < f11 && i18 == i16) || i18 > i16) {
                                        i14 = g4.f36438b;
                                        i16 = i18;
                                        f11 = f12;
                                        i13 = i15;
                                    }
                                }
                            }
                            i17++;
                            f10 = 0.0f;
                        }
                    }
                    i15++;
                    f10 = 0.0f;
                }
                if (i13 != -1) {
                    b bVar3 = this.f36421f[i13];
                    bVar3.f36405a.f36439c = -1;
                    bVar3.g(((g[]) this.f36426l.f36413d)[i14]);
                    g gVar = bVar3.f36405a;
                    gVar.f36439c = i13;
                    gVar.j(this, bVar3);
                } else {
                    z11 = true;
                }
                if (i12 > this.f36423i / 2) {
                    z11 = true;
                }
                f10 = 0.0f;
                i10 = 1;
            }
        }
        r(fVar);
        i();
    }

    public final void r(b bVar) {
        for (int i10 = 0; i10 < this.f36423i; i10++) {
            this.h[i10] = false;
        }
        boolean z10 = false;
        int i11 = 0;
        while (!z10) {
            i11++;
            if (i11 >= this.f36423i * 2) {
                return;
            }
            g gVar = bVar.f36405a;
            if (gVar != null) {
                this.h[gVar.f36438b] = true;
            }
            g a10 = bVar.a(this.h);
            if (a10 != null) {
                boolean[] zArr = this.h;
                int i12 = a10.f36438b;
                if (zArr[i12]) {
                    return;
                } else {
                    zArr[i12] = true;
                }
            }
            if (a10 != null) {
                float f10 = Float.MAX_VALUE;
                int i13 = -1;
                for (int i14 = 0; i14 < this.f36424j; i14++) {
                    b bVar2 = this.f36421f[i14];
                    if (bVar2.f36405a.f36445q != g.a.UNRESTRICTED && !bVar2.f36409e && bVar2.f36408d.a(a10)) {
                        float d5 = bVar2.f36408d.d(a10);
                        if (d5 < 0.0f) {
                            float f11 = (-bVar2.f36406b) / d5;
                            if (f11 < f10) {
                                i13 = i14;
                                f10 = f11;
                            }
                        }
                    }
                }
                if (i13 > -1) {
                    b bVar3 = this.f36421f[i13];
                    bVar3.f36405a.f36439c = -1;
                    bVar3.g(a10);
                    g gVar2 = bVar3.f36405a;
                    gVar2.f36439c = i13;
                    gVar2.j(this, bVar3);
                }
            } else {
                z10 = true;
            }
        }
    }

    public final void s() {
        for (int i10 = 0; i10 < this.f36424j; i10++) {
            b[] bVarArr = this.f36421f;
            b bVar = bVarArr[i10];
            if (bVar != null) {
                e eVar = (e) this.f36426l.f36411b;
                int i11 = eVar.f36431b;
                Object[] objArr = eVar.f36430a;
                if (i11 < objArr.length) {
                    objArr[i11] = bVar;
                    eVar.f36431b = i11 + 1;
                }
            }
            bVarArr[i10] = null;
        }
    }

    public final void t() {
        c cVar;
        int i10 = 0;
        while (true) {
            cVar = this.f36426l;
            g[] gVarArr = (g[]) cVar.f36413d;
            if (i10 >= gVarArr.length) {
                break;
            }
            g gVar = gVarArr[i10];
            if (gVar != null) {
                gVar.h();
            }
            i10++;
        }
        e eVar = (e) cVar.f36412c;
        g[] gVarArr2 = this.f36427m;
        int i11 = this.f36428n;
        eVar.getClass();
        if (i11 > gVarArr2.length) {
            i11 = gVarArr2.length;
        }
        for (int i12 = 0; i12 < i11; i12++) {
            g gVar2 = gVarArr2[i12];
            int i13 = eVar.f36431b;
            Object[] objArr = eVar.f36430a;
            if (i13 < objArr.length) {
                objArr[i13] = gVar2;
                eVar.f36431b = i13 + 1;
            }
        }
        this.f36428n = 0;
        Arrays.fill((g[]) cVar.f36413d, (Object) null);
        this.f36417b = 0;
        f fVar = this.f36418c;
        fVar.h = 0;
        fVar.f36406b = 0.0f;
        this.f36423i = 1;
        for (int i14 = 0; i14 < this.f36424j; i14++) {
            b bVar = this.f36421f[i14];
        }
        s();
        this.f36424j = 0;
        this.f36429o = new b(cVar);
    }
}
