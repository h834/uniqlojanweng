package d4;

import androidx.media3.common.i;
import d4.d0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: DefaultTsPayloadReaderFactory.java */
/* loaded from: classes.dex */
public final class g implements d0.c {

    /* renamed from: a, reason: collision with root package name */
    public final int f11523a;

    /* renamed from: b, reason: collision with root package name */
    public final List<androidx.media3.common.i> f11524b;

    public g(int i10, List<androidx.media3.common.i> list) {
        this.f11523a = i10;
        this.f11524b = list;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:25:0x0030. Please report as an issue. */
    @Override // d4.d0.c
    public final d0 a(int i10, d0.b bVar) {
        if (i10 != 2) {
            String str = bVar.f11482a;
            if (i10 != 3 && i10 != 4) {
                if (i10 != 21) {
                    if (i10 != 27) {
                        if (i10 != 36) {
                            if (i10 != 89) {
                                if (i10 != 138) {
                                    if (i10 != 172) {
                                        if (i10 != 257) {
                                            if (i10 != 134) {
                                                if (i10 != 135) {
                                                    switch (i10) {
                                                        case 15:
                                                            if (c(2)) {
                                                                return null;
                                                            }
                                                            return new t(new f(str, false));
                                                        case 16:
                                                            return new t(new l(new e0(b(bVar))));
                                                        case 17:
                                                            if (c(2)) {
                                                                return null;
                                                            }
                                                            return new t(new p(str));
                                                        default:
                                                            switch (i10) {
                                                                case 128:
                                                                    break;
                                                                case 129:
                                                                    break;
                                                                case 130:
                                                                    if (!c(64)) {
                                                                        return null;
                                                                    }
                                                                    break;
                                                                default:
                                                                    return null;
                                                            }
                                                    }
                                                }
                                                return new t(new b(str));
                                            }
                                            if (c(16)) {
                                                return null;
                                            }
                                            return new y(new s("application/x-scte35"));
                                        }
                                        return new y(new s("application/vnd.dvb.ait"));
                                    }
                                    return new t(new d(str));
                                }
                                return new t(new h(str));
                            }
                            return new t(new i(bVar.f11483b));
                        }
                        return new t(new n(new z(b(bVar))));
                    }
                    if (c(4)) {
                        return null;
                    }
                    return new t(new m(new z(b(bVar)), c(1), c(8)));
                }
                return new t(new o());
            }
            return new t(new q(str));
        }
        return new t(new k(new e0(b(bVar))));
    }

    public final List<androidx.media3.common.i> b(d0.b bVar) {
        boolean z10;
        String str;
        int i10;
        List<byte[]> list;
        boolean z11;
        byte[] bArr;
        boolean c10 = c(32);
        List<androidx.media3.common.i> list2 = this.f11524b;
        if (c10) {
            return list2;
        }
        d2.q qVar = new d2.q(bVar.f11484c);
        while (qVar.f11345c - qVar.f11344b > 0) {
            int v4 = qVar.v();
            int v10 = qVar.f11344b + qVar.v();
            if (v4 == 134) {
                ArrayList arrayList = new ArrayList();
                int v11 = qVar.v() & 31;
                for (int i11 = 0; i11 < v11; i11++) {
                    String s10 = qVar.s(3);
                    int v12 = qVar.v();
                    if ((v12 & 128) != 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (z10) {
                        i10 = v12 & 63;
                        str = "application/cea-708";
                    } else {
                        str = "application/cea-608";
                        i10 = 1;
                    }
                    byte v13 = (byte) qVar.v();
                    qVar.H(1);
                    if (z10) {
                        if ((v13 & 64) != 0) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (z11) {
                            bArr = new byte[]{1};
                        } else {
                            bArr = new byte[]{0};
                        }
                        list = Collections.singletonList(bArr);
                    } else {
                        list = null;
                    }
                    i.a aVar = new i.a();
                    aVar.f3988k = str;
                    aVar.f3981c = s10;
                    aVar.C = i10;
                    aVar.f3990m = list;
                    arrayList.add(new androidx.media3.common.i(aVar));
                }
                list2 = arrayList;
            }
            qVar.G(v10);
        }
        return list2;
    }

    public final boolean c(int i10) {
        if ((i10 & this.f11523a) != 0) {
            return true;
        }
        return false;
    }
}
