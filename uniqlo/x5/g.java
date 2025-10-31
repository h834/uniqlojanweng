package x5;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;

/* compiled from: PathKeyframe.java */
/* loaded from: classes.dex */
public final class g extends h6.a<PointF> {

    /* renamed from: o, reason: collision with root package name */
    public Path f35147o;

    /* renamed from: p, reason: collision with root package name */
    public final h6.a<PointF> f35148p;

    public g(u5.c cVar, h6.a<PointF> aVar) {
        super(cVar, aVar.f15573b, aVar.f15574c, aVar.f15575d, aVar.f15576e, aVar.f15577f);
        this.f35148p = aVar;
        d();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d() {
        boolean z10;
        T t7 = this.f15574c;
        T t10 = this.f15573b;
        if (t7 != 0 && t10 != 0 && ((PointF) t10).equals(((PointF) t7).x, ((PointF) t7).y)) {
            z10 = true;
        } else {
            z10 = false;
        }
        T t11 = this.f15574c;
        if (t11 != 0 && !z10) {
            PointF pointF = (PointF) t10;
            PointF pointF2 = (PointF) t11;
            h6.a<PointF> aVar = this.f35148p;
            PointF pointF3 = aVar.f15583m;
            PointF pointF4 = aVar.f15584n;
            PathMeasure pathMeasure = g6.g.f14642a;
            Path path = new Path();
            path.moveTo(pointF.x, pointF.y);
            if (pointF3 != null && pointF4 != null && (pointF3.length() != 0.0f || pointF4.length() != 0.0f)) {
                float f10 = pointF3.x + pointF.x;
                float f11 = pointF.y + pointF3.y;
                float f12 = pointF2.x;
                float f13 = f12 + pointF4.x;
                float f14 = pointF2.y;
                path.cubicTo(f10, f11, f13, f14 + pointF4.y, f12, f14);
            } else {
                path.lineTo(pointF2.x, pointF2.y);
            }
            this.f35147o = path;
        }
    }
}
