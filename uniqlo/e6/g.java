package e6;

import f6.c;
import z5.b;

/* compiled from: DocumentDataParser.java */
/* loaded from: classes.dex */
public final class g implements d0<z5.b> {

    /* renamed from: a, reason: collision with root package name */
    public static final g f12521a = new g();

    /* renamed from: b, reason: collision with root package name */
    public static final c.a f12522b = c.a.a("t", "f", "s", "j", "tr", "lh", "ls", "fc", "sc", "sw", "of");

    @Override // e6.d0
    public final z5.b e(f6.c cVar, float f10) {
        b.a aVar = b.a.CENTER;
        cVar.h();
        b.a aVar2 = aVar;
        String str = null;
        String str2 = null;
        float f11 = 0.0f;
        float f12 = 0.0f;
        float f13 = 0.0f;
        float f14 = 0.0f;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        boolean z10 = true;
        while (cVar.e0()) {
            switch (cVar.u0(f12522b)) {
                case 0:
                    str = cVar.n0();
                    break;
                case 1:
                    str2 = cVar.n0();
                    break;
                case 2:
                    f11 = (float) cVar.i0();
                    break;
                case 3:
                    int m02 = cVar.m0();
                    aVar2 = b.a.CENTER;
                    if (m02 <= aVar2.ordinal() && m02 >= 0) {
                        aVar2 = b.a.values()[m02];
                        break;
                    }
                    break;
                case 4:
                    i10 = cVar.m0();
                    break;
                case 5:
                    f12 = (float) cVar.i0();
                    break;
                case 6:
                    f13 = (float) cVar.i0();
                    break;
                case 7:
                    i11 = m.a(cVar);
                    break;
                case 8:
                    i12 = m.a(cVar);
                    break;
                case 9:
                    f14 = (float) cVar.i0();
                    break;
                case 10:
                    z10 = cVar.h0();
                    break;
                default:
                    cVar.y0();
                    cVar.B0();
                    break;
            }
        }
        cVar.M();
        return new z5.b(str, str2, f11, aVar2, i10, f12, f13, i11, i12, f14, z10);
    }
}
