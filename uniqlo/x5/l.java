package x5;

import android.graphics.PointF;
import java.util.ArrayList;
import java.util.Collections;
import x5.a;

/* compiled from: SplitDimensionPathKeyframeAnimation.java */
/* loaded from: classes.dex */
public final class l extends a<PointF, PointF> {

    /* renamed from: i, reason: collision with root package name */
    public final PointF f35157i;

    /* renamed from: j, reason: collision with root package name */
    public final a<Float, Float> f35158j;

    /* renamed from: k, reason: collision with root package name */
    public final a<Float, Float> f35159k;

    public l(c cVar, c cVar2) {
        super(Collections.emptyList());
        this.f35157i = new PointF();
        this.f35158j = cVar;
        this.f35159k = cVar2;
        i(this.f35136d);
    }

    @Override // x5.a
    public final PointF f() {
        return this.f35157i;
    }

    @Override // x5.a
    public final PointF g(h6.a<PointF> aVar, float f10) {
        return this.f35157i;
    }

    @Override // x5.a
    public final void i(float f10) {
        a<Float, Float> aVar = this.f35158j;
        aVar.i(f10);
        a<Float, Float> aVar2 = this.f35159k;
        aVar2.i(f10);
        this.f35157i.set(aVar.f().floatValue(), aVar2.f().floatValue());
        int i10 = 0;
        while (true) {
            ArrayList arrayList = this.f35133a;
            if (i10 < arrayList.size()) {
                ((a.InterfaceC0510a) arrayList.get(i10)).a();
                i10++;
            } else {
                return;
            }
        }
    }
}
