package t3;

import androidx.media3.common.i;
import androidx.media3.common.m;
import b3.i0;
import d2.q;
import d2.y;
import java.util.ArrayList;
import java.util.Arrays;
import t3.h;
import xd.t;

/* compiled from: OpusReader.java */
/* loaded from: classes.dex */
public final class g extends h {

    /* renamed from: o, reason: collision with root package name */
    public static final byte[] f31501o = {79, 112, 117, 115, 72, 101, 97, 100};

    /* renamed from: p, reason: collision with root package name */
    public static final byte[] f31502p = {79, 112, 117, 115, 84, 97, 103, 115};

    /* renamed from: n, reason: collision with root package name */
    public boolean f31503n;

    public static boolean e(q qVar, byte[] bArr) {
        int i10 = qVar.f11345c;
        int i11 = qVar.f11344b;
        if (i10 - i11 < bArr.length) {
            return false;
        }
        byte[] bArr2 = new byte[bArr.length];
        qVar.d(bArr2, 0, bArr.length);
        qVar.G(i11);
        return Arrays.equals(bArr2, bArr);
    }

    @Override // t3.h
    public final long b(q qVar) {
        byte[] bArr = qVar.f11343a;
        byte b9 = 0;
        byte b10 = bArr[0];
        if (bArr.length > 1) {
            b9 = bArr[1];
        }
        return (this.f31511i * fe.b.l(b10, b9)) / 1000000;
    }

    @Override // t3.h
    public final boolean c(q qVar, long j10, h.a aVar) {
        if (e(qVar, f31501o)) {
            byte[] copyOf = Arrays.copyOf(qVar.f11343a, qVar.f11345c);
            int i10 = copyOf[9] & 255;
            ArrayList i11 = fe.b.i(copyOf);
            if (aVar.f31516a != null) {
                return true;
            }
            i.a aVar2 = new i.a();
            aVar2.f3988k = "audio/opus";
            aVar2.f4000x = i10;
            aVar2.f4001y = 48000;
            aVar2.f3990m = i11;
            aVar.f31516a = new androidx.media3.common.i(aVar2);
            return true;
        }
        if (e(qVar, f31502p)) {
            ac.g.j(aVar.f31516a);
            if (this.f31503n) {
                return true;
            }
            this.f31503n = true;
            qVar.H(8);
            m a10 = i0.a(t.r(i0.b(qVar, false, false).f6504a));
            if (a10 == null) {
                return true;
            }
            androidx.media3.common.i iVar = aVar.f31516a;
            iVar.getClass();
            i.a aVar3 = new i.a(iVar);
            m mVar = aVar.f31516a.f3971r;
            if (mVar != null) {
                m.b[] bVarArr = mVar.f4174a;
                if (bVarArr.length != 0) {
                    int i12 = y.f11361a;
                    m.b[] bVarArr2 = a10.f4174a;
                    Object[] copyOf2 = Arrays.copyOf(bVarArr2, bVarArr2.length + bVarArr.length);
                    System.arraycopy(bVarArr, 0, copyOf2, bVarArr2.length, bVarArr.length);
                    a10 = new m(a10.f4175b, (m.b[]) copyOf2);
                }
            }
            aVar3.f3986i = a10;
            aVar.f31516a = new androidx.media3.common.i(aVar3);
            return true;
        }
        ac.g.j(aVar.f31516a);
        return false;
    }

    @Override // t3.h
    public final void d(boolean z10) {
        super.d(z10);
        if (z10) {
            this.f31503n = false;
        }
    }
}
