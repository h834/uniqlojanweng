package d4;

import androidx.media3.common.i;
import b3.f0;
import d4.d0;
import java.util.Collections;
import java.util.List;

/* compiled from: DvbSubtitleReader.java */
/* loaded from: classes.dex */
public final class i implements j {

    /* renamed from: a, reason: collision with root package name */
    public final List<d0.a> f11535a;

    /* renamed from: b, reason: collision with root package name */
    public final f0[] f11536b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f11537c;

    /* renamed from: d, reason: collision with root package name */
    public int f11538d;

    /* renamed from: e, reason: collision with root package name */
    public int f11539e;

    /* renamed from: f, reason: collision with root package name */
    public long f11540f = -9223372036854775807L;

    public i(List<d0.a> list) {
        this.f11535a = list;
        this.f11536b = new f0[list.size()];
    }

    @Override // d4.j
    public final void a(d2.q qVar) {
        boolean z10;
        boolean z11;
        if (this.f11537c) {
            if (this.f11538d == 2) {
                if (qVar.f11345c - qVar.f11344b == 0) {
                    z11 = false;
                } else {
                    if (qVar.v() != 32) {
                        this.f11537c = false;
                    }
                    this.f11538d--;
                    z11 = this.f11537c;
                }
                if (!z11) {
                    return;
                }
            }
            if (this.f11538d == 1) {
                if (qVar.f11345c - qVar.f11344b == 0) {
                    z10 = false;
                } else {
                    if (qVar.v() != 0) {
                        this.f11537c = false;
                    }
                    this.f11538d--;
                    z10 = this.f11537c;
                }
                if (!z10) {
                    return;
                }
            }
            int i10 = qVar.f11344b;
            int i11 = qVar.f11345c - i10;
            for (f0 f0Var : this.f11536b) {
                qVar.G(i10);
                f0Var.a(i11, qVar);
            }
            this.f11539e += i11;
        }
    }

    @Override // d4.j
    public final void c() {
        this.f11537c = false;
        this.f11540f = -9223372036854775807L;
    }

    @Override // d4.j
    public final void d() {
        if (this.f11537c) {
            if (this.f11540f != -9223372036854775807L) {
                for (f0 f0Var : this.f11536b) {
                    f0Var.b(this.f11540f, 1, this.f11539e, 0, null);
                }
            }
            this.f11537c = false;
        }
    }

    @Override // d4.j
    public final void e(b3.p pVar, d0.d dVar) {
        int i10 = 0;
        while (true) {
            f0[] f0VarArr = this.f11536b;
            if (i10 < f0VarArr.length) {
                d0.a aVar = this.f11535a.get(i10);
                dVar.a();
                dVar.b();
                f0 t7 = pVar.t(dVar.f11488d, 3);
                i.a aVar2 = new i.a();
                dVar.b();
                aVar2.f3979a = dVar.f11489e;
                aVar2.f3988k = "application/dvbsubs";
                aVar2.f3990m = Collections.singletonList(aVar.f11481b);
                aVar2.f3981c = aVar.f11480a;
                t7.c(new androidx.media3.common.i(aVar2));
                f0VarArr[i10] = t7;
                i10++;
            } else {
                return;
            }
        }
    }

    @Override // d4.j
    public final void f(int i10, long j10) {
        if ((i10 & 4) == 0) {
            return;
        }
        this.f11537c = true;
        if (j10 != -9223372036854775807L) {
            this.f11540f = j10;
        }
        this.f11539e = 0;
        this.f11538d = 2;
    }
}
