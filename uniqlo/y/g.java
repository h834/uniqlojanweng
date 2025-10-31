package y;

import java.util.Arrays;

/* compiled from: SolverVariable.java */
/* loaded from: classes.dex */
public final class g implements Comparable<g> {

    /* renamed from: a, reason: collision with root package name */
    public boolean f36437a;

    /* renamed from: e, reason: collision with root package name */
    public float f36441e;

    /* renamed from: q, reason: collision with root package name */
    public a f36445q;

    /* renamed from: b, reason: collision with root package name */
    public int f36438b = -1;

    /* renamed from: c, reason: collision with root package name */
    public int f36439c = -1;

    /* renamed from: d, reason: collision with root package name */
    public int f36440d = 0;

    /* renamed from: f, reason: collision with root package name */
    public boolean f36442f = false;

    /* renamed from: i, reason: collision with root package name */
    public final float[] f36443i = new float[9];

    /* renamed from: p, reason: collision with root package name */
    public final float[] f36444p = new float[9];

    /* renamed from: r, reason: collision with root package name */
    public b[] f36446r = new b[16];

    /* renamed from: s, reason: collision with root package name */
    public int f36447s = 0;

    /* renamed from: t, reason: collision with root package name */
    public int f36448t = 0;

    /* compiled from: SolverVariable.java */
    /* loaded from: classes.dex */
    public enum a {
        UNRESTRICTED,
        CONSTANT,
        SLACK,
        ERROR,
        UNKNOWN
    }

    public g(a aVar) {
        this.f36445q = aVar;
    }

    @Override // java.lang.Comparable
    public final int compareTo(g gVar) {
        return this.f36438b - gVar.f36438b;
    }

    public final void d(b bVar) {
        int i10 = 0;
        while (true) {
            int i11 = this.f36447s;
            if (i10 < i11) {
                if (this.f36446r[i10] == bVar) {
                    return;
                } else {
                    i10++;
                }
            } else {
                b[] bVarArr = this.f36446r;
                if (i11 >= bVarArr.length) {
                    this.f36446r = (b[]) Arrays.copyOf(bVarArr, bVarArr.length * 2);
                }
                b[] bVarArr2 = this.f36446r;
                int i12 = this.f36447s;
                bVarArr2[i12] = bVar;
                this.f36447s = i12 + 1;
                return;
            }
        }
    }

    public final void e(b bVar) {
        int i10 = this.f36447s;
        int i11 = 0;
        while (i11 < i10) {
            if (this.f36446r[i11] == bVar) {
                while (i11 < i10 - 1) {
                    b[] bVarArr = this.f36446r;
                    int i12 = i11 + 1;
                    bVarArr[i11] = bVarArr[i12];
                    i11 = i12;
                }
                this.f36447s--;
                return;
            }
            i11++;
        }
    }

    public final void h() {
        this.f36445q = a.UNKNOWN;
        this.f36440d = 0;
        this.f36438b = -1;
        this.f36439c = -1;
        this.f36441e = 0.0f;
        this.f36442f = false;
        int i10 = this.f36447s;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f36446r[i11] = null;
        }
        this.f36447s = 0;
        this.f36448t = 0;
        this.f36437a = false;
        Arrays.fill(this.f36444p, 0.0f);
    }

    public final void i(d dVar, float f10) {
        this.f36441e = f10;
        this.f36442f = true;
        int i10 = this.f36447s;
        this.f36439c = -1;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f36446r[i11].h(dVar, this, false);
        }
        this.f36447s = 0;
    }

    public final void j(d dVar, b bVar) {
        int i10 = this.f36447s;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f36446r[i11].i(dVar, bVar, false);
        }
        this.f36447s = 0;
    }

    public final String toString() {
        return "" + this.f36438b;
    }
}
