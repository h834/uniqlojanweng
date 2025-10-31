package t3;

import androidx.media3.common.ParserException;
import b3.o;
import d2.q;
import java.io.EOFException;

/* compiled from: OggPageHeader.java */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public int f31494a;

    /* renamed from: b, reason: collision with root package name */
    public long f31495b;

    /* renamed from: c, reason: collision with root package name */
    public int f31496c;

    /* renamed from: d, reason: collision with root package name */
    public int f31497d;

    /* renamed from: e, reason: collision with root package name */
    public int f31498e;

    /* renamed from: f, reason: collision with root package name */
    public final int[] f31499f = new int[255];

    /* renamed from: g, reason: collision with root package name */
    public final q f31500g = new q(255);

    public final boolean a(o oVar, boolean z10) {
        boolean z11;
        boolean z12;
        this.f31494a = 0;
        this.f31495b = 0L;
        this.f31496c = 0;
        this.f31497d = 0;
        this.f31498e = 0;
        q qVar = this.f31500g;
        qVar.D(27);
        try {
            z11 = oVar.d(qVar.f11343a, 0, 27, z10);
        } catch (EOFException e10) {
            if (z10) {
                z11 = false;
            } else {
                throw e10;
            }
        }
        if (!z11 || qVar.w() != 1332176723) {
            return false;
        }
        if (qVar.v() != 0) {
            if (z10) {
                return false;
            }
            throw ParserException.c("unsupported bit stream revision");
        }
        this.f31494a = qVar.v();
        this.f31495b = qVar.j();
        qVar.l();
        qVar.l();
        qVar.l();
        int v4 = qVar.v();
        this.f31496c = v4;
        this.f31497d = v4 + 27;
        qVar.D(v4);
        try {
            z12 = oVar.d(qVar.f11343a, 0, this.f31496c, z10);
        } catch (EOFException e11) {
            if (z10) {
                z12 = false;
            } else {
                throw e11;
            }
        }
        if (!z12) {
            return false;
        }
        for (int i10 = 0; i10 < this.f31496c; i10++) {
            int v10 = qVar.v();
            this.f31499f[i10] = v10;
            this.f31498e += v10;
        }
        return true;
    }

    public final boolean b(o oVar, long j10) {
        boolean z10;
        boolean z11;
        if (oVar.getPosition() == oVar.e()) {
            z10 = true;
        } else {
            z10 = false;
        }
        ac.g.c(z10);
        q qVar = this.f31500g;
        qVar.D(4);
        while (true) {
            if (j10 != -1 && oVar.getPosition() + 4 >= j10) {
                break;
            }
            try {
                z11 = oVar.d(qVar.f11343a, 0, 4, true);
            } catch (EOFException unused) {
                z11 = false;
            }
            if (!z11) {
                break;
            }
            qVar.G(0);
            if (qVar.w() == 1332176723) {
                oVar.i();
                return true;
            }
            oVar.j(1);
        }
        do {
            if (j10 != -1 && oVar.getPosition() >= j10) {
                break;
            }
        } while (oVar.g(1) != -1);
        return false;
    }
}
