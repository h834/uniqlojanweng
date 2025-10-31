package x5;

import android.graphics.PointF;
import java.util.List;

/* compiled from: PointKeyframeAnimation.java */
/* loaded from: classes.dex */
public final class i extends f<PointF> {

    /* renamed from: i, reason: collision with root package name */
    public final PointF f35153i;

    public i(List<h6.a<PointF>> list) {
        super(list);
        this.f35153i = new PointF();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // x5.a
    public final Object g(h6.a aVar, float f10) {
        T t7;
        T t10 = aVar.f15573b;
        if (t10 != 0 && (t7 = aVar.f15574c) != 0) {
            PointF pointF = (PointF) t10;
            PointF pointF2 = (PointF) t7;
            h6.c cVar = this.f35137e;
            if (cVar != null) {
                aVar.f15577f.floatValue();
                e();
                PointF pointF3 = (PointF) cVar.d(pointF, pointF2);
                if (pointF3 != null) {
                    return pointF3;
                }
            }
            PointF pointF4 = this.f35153i;
            float f11 = pointF.x;
            float a10 = androidx.activity.b.a(pointF2.x, f11, f10, f11);
            float f12 = pointF.y;
            pointF4.set(a10, ((pointF2.y - f12) * f10) + f12);
            return pointF4;
        }
        throw new IllegalStateException("Missing values for keyframe.");
    }
}
