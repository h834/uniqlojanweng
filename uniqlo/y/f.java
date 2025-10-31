package y;

import a2.p;
import java.util.Arrays;
import java.util.Comparator;
import y.b;

/* compiled from: PriorityGoalRow.java */
/* loaded from: classes.dex */
public final class f extends y.b {

    /* renamed from: f, reason: collision with root package name */
    public g[] f36432f;

    /* renamed from: g, reason: collision with root package name */
    public g[] f36433g;
    public int h;

    /* renamed from: i, reason: collision with root package name */
    public final b f36434i;

    /* compiled from: PriorityGoalRow.java */
    /* loaded from: classes.dex */
    public class a implements Comparator<g> {
        @Override // java.util.Comparator
        public final int compare(g gVar, g gVar2) {
            return gVar.f36438b - gVar2.f36438b;
        }
    }

    /* compiled from: PriorityGoalRow.java */
    /* loaded from: classes.dex */
    public class b {

        /* renamed from: a, reason: collision with root package name */
        public g f36435a;

        public b() {
        }

        public final String toString() {
            String str = "[ ";
            if (this.f36435a != null) {
                for (int i10 = 0; i10 < 9; i10++) {
                    StringBuilder o10 = a0.a.o(str);
                    o10.append(this.f36435a.f36444p[i10]);
                    o10.append(" ");
                    str = o10.toString();
                }
            }
            StringBuilder m4 = p.m(str, "] ");
            m4.append(this.f36435a);
            return m4.toString();
        }
    }

    public f(c cVar) {
        super(cVar);
        this.f36432f = new g[128];
        this.f36433g = new g[128];
        this.h = 0;
        this.f36434i = new b();
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x004d, code lost:
    
        if (r9 < r8) goto L30;
     */
    @Override // y.b, y.d.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final g a(boolean[] zArr) {
        int i10 = -1;
        for (int i11 = 0; i11 < this.h; i11++) {
            g[] gVarArr = this.f36432f;
            g gVar = gVarArr[i11];
            if (!zArr[gVar.f36438b]) {
                b bVar = this.f36434i;
                bVar.f36435a = gVar;
                boolean z10 = true;
                int i12 = 8;
                if (i10 == -1) {
                    while (i12 >= 0) {
                        float f10 = bVar.f36435a.f36444p[i12];
                        if (f10 > 0.0f) {
                            break;
                        }
                        if (f10 < 0.0f) {
                            break;
                        }
                        i12--;
                    }
                    z10 = false;
                    if (!z10) {
                    }
                    i10 = i11;
                } else {
                    g gVar2 = gVarArr[i10];
                    while (true) {
                        if (i12 < 0) {
                            break;
                        }
                        float f11 = gVar2.f36444p[i12];
                        float f12 = bVar.f36435a.f36444p[i12];
                        if (f12 == f11) {
                            i12--;
                        }
                    }
                    z10 = false;
                    if (!z10) {
                    }
                    i10 = i11;
                }
            }
        }
        if (i10 == -1) {
            return null;
        }
        return this.f36432f[i10];
    }

    @Override // y.b
    public final boolean e() {
        if (this.h == 0) {
            return true;
        }
        return false;
    }

    @Override // y.b
    public final void i(d dVar, y.b bVar, boolean z10) {
        boolean z11;
        g gVar = bVar.f36405a;
        if (gVar == null) {
            return;
        }
        b.a aVar = bVar.f36408d;
        int e10 = aVar.e();
        for (int i10 = 0; i10 < e10; i10++) {
            g g4 = aVar.g(i10);
            float i11 = aVar.i(i10);
            b bVar2 = this.f36434i;
            bVar2.f36435a = g4;
            boolean z12 = g4.f36437a;
            float[] fArr = gVar.f36444p;
            if (z12) {
                boolean z13 = true;
                for (int i12 = 0; i12 < 9; i12++) {
                    float[] fArr2 = bVar2.f36435a.f36444p;
                    float f10 = (fArr[i12] * i11) + fArr2[i12];
                    fArr2[i12] = f10;
                    if (Math.abs(f10) < 1.0E-4f) {
                        bVar2.f36435a.f36444p[i12] = 0.0f;
                    } else {
                        z13 = false;
                    }
                }
                if (z13) {
                    f.this.k(bVar2.f36435a);
                }
                z11 = false;
            } else {
                for (int i13 = 0; i13 < 9; i13++) {
                    float f11 = fArr[i13];
                    if (f11 != 0.0f) {
                        float f12 = f11 * i11;
                        if (Math.abs(f12) < 1.0E-4f) {
                            f12 = 0.0f;
                        }
                        bVar2.f36435a.f36444p[i13] = f12;
                    } else {
                        bVar2.f36435a.f36444p[i13] = 0.0f;
                    }
                }
                z11 = true;
            }
            if (z11) {
                j(g4);
            }
            this.f36406b = (bVar.f36406b * i11) + this.f36406b;
        }
        k(gVar);
    }

    public final void j(g gVar) {
        int i10;
        int i11 = this.h + 1;
        g[] gVarArr = this.f36432f;
        if (i11 > gVarArr.length) {
            g[] gVarArr2 = (g[]) Arrays.copyOf(gVarArr, gVarArr.length * 2);
            this.f36432f = gVarArr2;
            this.f36433g = (g[]) Arrays.copyOf(gVarArr2, gVarArr2.length * 2);
        }
        g[] gVarArr3 = this.f36432f;
        int i12 = this.h;
        gVarArr3[i12] = gVar;
        int i13 = i12 + 1;
        this.h = i13;
        if (i13 > 1 && gVarArr3[i13 - 1].f36438b > gVar.f36438b) {
            int i14 = 0;
            while (true) {
                i10 = this.h;
                if (i14 >= i10) {
                    break;
                }
                this.f36433g[i14] = this.f36432f[i14];
                i14++;
            }
            Arrays.sort(this.f36433g, 0, i10, new a());
            for (int i15 = 0; i15 < this.h; i15++) {
                this.f36432f[i15] = this.f36433g[i15];
            }
        }
        gVar.f36437a = true;
        gVar.d(this);
    }

    public final void k(g gVar) {
        int i10 = 0;
        while (i10 < this.h) {
            if (this.f36432f[i10] == gVar) {
                while (true) {
                    int i11 = this.h;
                    if (i10 < i11 - 1) {
                        g[] gVarArr = this.f36432f;
                        int i12 = i10 + 1;
                        gVarArr[i10] = gVarArr[i12];
                        i10 = i12;
                    } else {
                        this.h = i11 - 1;
                        gVar.f36437a = false;
                        return;
                    }
                }
            } else {
                i10++;
            }
        }
    }

    @Override // y.b
    public final String toString() {
        String str = " goal -> (" + this.f36406b + ") : ";
        for (int i10 = 0; i10 < this.h; i10++) {
            g gVar = this.f36432f[i10];
            b bVar = this.f36434i;
            bVar.f36435a = gVar;
            str = str + bVar + " ";
        }
        return str;
    }
}
