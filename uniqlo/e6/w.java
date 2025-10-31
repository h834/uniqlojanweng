package e6;

import f6.c;

/* compiled from: ScaleXYParser.java */
/* loaded from: classes.dex */
public final class w implements d0<h6.d> {

    /* renamed from: a, reason: collision with root package name */
    public static final w f12550a = new w();

    @Override // e6.d0
    public final h6.d e(f6.c cVar, float f10) {
        boolean z10;
        if (cVar.s0() == c.b.BEGIN_ARRAY) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            cVar.a();
        }
        float i02 = (float) cVar.i0();
        float i03 = (float) cVar.i0();
        while (cVar.e0()) {
            cVar.B0();
        }
        if (z10) {
            cVar.C();
        }
        return new h6.d((i02 / 100.0f) * f10, (i03 / 100.0f) * f10);
    }
}
