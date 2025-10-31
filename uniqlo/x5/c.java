package x5;

import android.graphics.PointF;
import java.util.List;

/* compiled from: FloatKeyframeAnimation.java */
/* loaded from: classes.dex */
public final class c extends f<Float> {
    public c(List<h6.a<Float>> list) {
        super(list);
    }

    @Override // x5.a
    public final Object g(h6.a aVar, float f10) {
        return Float.valueOf(l(aVar, f10));
    }

    public final float k() {
        return l(b(), d());
    }

    public final float l(h6.a<Float> aVar, float f10) {
        if (aVar.f15573b != null && aVar.f15574c != null) {
            h6.c cVar = this.f35137e;
            Float f11 = aVar.f15573b;
            if (cVar != null) {
                aVar.f15577f.floatValue();
                Float f12 = aVar.f15574c;
                e();
                Float f13 = (Float) cVar.d(f11, f12);
                if (f13 != null) {
                    return f13.floatValue();
                }
            }
            if (aVar.f15578g == -3987645.8f) {
                aVar.f15578g = f11.floatValue();
            }
            float f14 = aVar.f15578g;
            if (aVar.h == -3987645.8f) {
                aVar.h = aVar.f15574c.floatValue();
            }
            float f15 = aVar.h;
            PointF pointF = g6.f.f14641a;
            return androidx.activity.b.a(f15, f14, f10, f14);
        }
        throw new IllegalStateException("Missing values for keyframe.");
    }
}
