package x5;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import java.util.List;

/* compiled from: PathKeyframeAnimation.java */
/* loaded from: classes.dex */
public final class h extends f<PointF> {

    /* renamed from: i, reason: collision with root package name */
    public final PointF f35149i;

    /* renamed from: j, reason: collision with root package name */
    public final float[] f35150j;

    /* renamed from: k, reason: collision with root package name */
    public g f35151k;

    /* renamed from: l, reason: collision with root package name */
    public final PathMeasure f35152l;

    public h(List<? extends h6.a<PointF>> list) {
        super(list);
        this.f35149i = new PointF();
        this.f35150j = new float[2];
        this.f35152l = new PathMeasure();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // x5.a
    public final Object g(h6.a aVar, float f10) {
        g gVar = (g) aVar;
        Path path = gVar.f35147o;
        if (path == null) {
            return (PointF) aVar.f15573b;
        }
        h6.c cVar = this.f35137e;
        if (cVar != null) {
            gVar.f15577f.floatValue();
            Object obj = gVar.f15574c;
            e();
            PointF pointF = (PointF) cVar.d(gVar.f15573b, obj);
            if (pointF != null) {
                return pointF;
            }
        }
        g gVar2 = this.f35151k;
        PathMeasure pathMeasure = this.f35152l;
        if (gVar2 != gVar) {
            pathMeasure.setPath(path, false);
            this.f35151k = gVar;
        }
        float length = pathMeasure.getLength() * f10;
        float[] fArr = this.f35150j;
        pathMeasure.getPosTan(length, fArr, null);
        PointF pointF2 = this.f35149i;
        pointF2.set(fArr[0], fArr[1]);
        return pointF2;
    }
}
