package t3;

import b3.o;
import d2.q;
import java.io.EOFException;

/* compiled from: OggPacket.java */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final e f31489a = new e();

    /* renamed from: b, reason: collision with root package name */
    public final q f31490b = new q(new byte[65025], 0);

    /* renamed from: c, reason: collision with root package name */
    public int f31491c = -1;

    /* renamed from: d, reason: collision with root package name */
    public int f31492d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f31493e;

    /* JADX WARN: Code restructure failed: missing block: B:38:0x005b, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(o oVar) {
        boolean z10;
        int i10;
        int i11;
        boolean z11;
        int i12;
        boolean z12 = this.f31493e;
        q qVar = this.f31490b;
        if (z12) {
            this.f31493e = false;
            qVar.D(0);
        }
        while (true) {
            boolean z13 = true;
            if (this.f31493e) {
                return true;
            }
            int i13 = this.f31491c;
            e eVar = this.f31489a;
            if (i13 < 0) {
                if (!eVar.b(oVar, -1L) || !eVar.a(oVar, true)) {
                    break;
                }
                int i14 = eVar.f31497d;
                if ((eVar.f31494a & 1) == 1 && qVar.f11345c == 0) {
                    this.f31492d = 0;
                    int i15 = 0;
                    do {
                        int i16 = this.f31492d;
                        int i17 = 0 + i16;
                        if (i17 >= eVar.f31496c) {
                            break;
                        }
                        this.f31492d = i16 + 1;
                        i12 = eVar.f31499f[i17];
                        i15 += i12;
                    } while (i12 == 255);
                    i14 += i15;
                    i11 = this.f31492d + 0;
                } else {
                    i11 = 0;
                }
                try {
                    oVar.j(i14);
                    z11 = true;
                } catch (EOFException unused) {
                    z11 = false;
                }
                if (!z11) {
                    return false;
                }
                this.f31491c = i11;
            }
            int i18 = this.f31491c;
            this.f31492d = 0;
            int i19 = 0;
            do {
                int i20 = this.f31492d;
                int i21 = i18 + i20;
                if (i21 >= eVar.f31496c) {
                    break;
                }
                this.f31492d = i20 + 1;
                i10 = eVar.f31499f[i21];
                i19 += i10;
            } while (i10 == 255);
            int i22 = this.f31491c + this.f31492d;
            if (i19 > 0) {
                qVar.a(qVar.f11345c + i19);
                try {
                    oVar.readFully(qVar.f11343a, qVar.f11345c, i19);
                    z10 = true;
                } catch (EOFException unused2) {
                    z10 = false;
                }
                if (!z10) {
                    return false;
                }
                qVar.F(qVar.f11345c + i19);
                if (eVar.f31499f[i22 - 1] == 255) {
                    z13 = false;
                }
                this.f31493e = z13;
            }
            if (i22 == eVar.f31496c) {
                i22 = -1;
            }
            this.f31491c = i22;
        }
    }
}
