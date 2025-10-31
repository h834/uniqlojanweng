package e6;

import android.graphics.PointF;
import f6.c;

/* compiled from: PointFParser.java */
/* loaded from: classes.dex */
public final class s implements d0<PointF> {

    /* renamed from: a, reason: collision with root package name */
    public static final s f12546a = new s();

    @Override // e6.d0
    public final PointF e(f6.c cVar, float f10) {
        c.b s02 = cVar.s0();
        if (s02 == c.b.BEGIN_ARRAY) {
            return m.b(cVar, f10);
        }
        if (s02 == c.b.BEGIN_OBJECT) {
            return m.b(cVar, f10);
        }
        if (s02 == c.b.NUMBER) {
            PointF pointF = new PointF(((float) cVar.i0()) * f10, ((float) cVar.i0()) * f10);
            while (cVar.e0()) {
                cVar.B0();
            }
            return pointF;
        }
        throw new IllegalArgumentException("Cannot convert json to point. Next token is " + s02);
    }
}
