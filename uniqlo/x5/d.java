package x5;

import aj.t;
import android.graphics.PointF;
import java.util.List;

/* compiled from: GradientColorKeyframeAnimation.java */
/* loaded from: classes.dex */
public final class d extends f<b6.c> {

    /* renamed from: i, reason: collision with root package name */
    public final b6.c f35146i;

    public d(List<h6.a<b6.c>> list) {
        super(list);
        b6.c cVar = list.get(0).f15573b;
        int length = cVar != null ? cVar.f6585b.length : 0;
        this.f35146i = new b6.c(new float[length], new int[length]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // x5.a
    public final Object g(h6.a aVar, float f10) {
        b6.c cVar = (b6.c) aVar.f15573b;
        b6.c cVar2 = (b6.c) aVar.f15574c;
        b6.c cVar3 = this.f35146i;
        cVar3.getClass();
        int[] iArr = cVar.f6585b;
        int length = iArr.length;
        int[] iArr2 = cVar2.f6585b;
        if (length == iArr2.length) {
            for (int i10 = 0; i10 < iArr.length; i10++) {
                float f11 = cVar.f6584a[i10];
                float f12 = cVar2.f6584a[i10];
                PointF pointF = g6.f.f14641a;
                cVar3.f6584a[i10] = androidx.activity.b.a(f12, f11, f10, f11);
                cVar3.f6585b[i10] = t.L(f10, iArr[i10], iArr2[i10]);
            }
            return cVar3;
        }
        StringBuilder sb2 = new StringBuilder("Cannot interpolate between gradients. Lengths vary (");
        sb2.append(iArr.length);
        sb2.append(" vs ");
        throw new IllegalArgumentException(a0.f.k(sb2, iArr2.length, ")"));
    }
}
