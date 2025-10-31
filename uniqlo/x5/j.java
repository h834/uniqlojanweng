package x5;

import android.graphics.PointF;
import java.util.List;

/* compiled from: ScaleKeyframeAnimation.java */
/* loaded from: classes.dex */
public final class j extends f<h6.d> {

    /* renamed from: i, reason: collision with root package name */
    public final h6.d f35154i;

    public j(List<h6.a<h6.d>> list) {
        super(list);
        this.f35154i = new h6.d();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // x5.a
    public final Object g(h6.a aVar, float f10) {
        T t7;
        T t10 = aVar.f15573b;
        if (t10 != 0 && (t7 = aVar.f15574c) != 0) {
            h6.d dVar = (h6.d) t10;
            h6.d dVar2 = (h6.d) t7;
            h6.c cVar = this.f35137e;
            if (cVar != null) {
                aVar.f15577f.floatValue();
                e();
                h6.d dVar3 = (h6.d) cVar.d(dVar, dVar2);
                if (dVar3 != null) {
                    return dVar3;
                }
            }
            float f11 = dVar.f15590a;
            float f12 = dVar2.f15590a;
            PointF pointF = g6.f.f14641a;
            float a10 = androidx.activity.b.a(f12, f11, f10, f11);
            float f13 = dVar.f15591b;
            float a11 = androidx.activity.b.a(dVar2.f15591b, f13, f10, f13);
            h6.d dVar4 = this.f35154i;
            dVar4.f15590a = a10;
            dVar4.f15591b = a11;
            return dVar4;
        }
        throw new IllegalStateException("Missing values for keyframe.");
    }
}
