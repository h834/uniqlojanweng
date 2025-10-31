package x5;

import android.graphics.PointF;
import java.util.List;

/* compiled from: IntegerKeyframeAnimation.java */
/* loaded from: classes.dex */
public final class e extends f<Integer> {
    public e(List<h6.a<Integer>> list) {
        super(list);
    }

    @Override // x5.a
    public final Object g(h6.a aVar, float f10) {
        return Integer.valueOf(k(aVar, f10));
    }

    public final int k(h6.a<Integer> aVar, float f10) {
        if (aVar.f15573b != null && aVar.f15574c != null) {
            h6.c cVar = this.f35137e;
            Integer num = aVar.f15573b;
            if (cVar != null) {
                aVar.f15577f.floatValue();
                Integer num2 = aVar.f15574c;
                e();
                Integer num3 = (Integer) cVar.d(num, num2);
                if (num3 != null) {
                    return num3.intValue();
                }
            }
            if (aVar.f15579i == 784923401) {
                aVar.f15579i = num.intValue();
            }
            int i10 = aVar.f15579i;
            if (aVar.f15580j == 784923401) {
                aVar.f15580j = aVar.f15574c.intValue();
            }
            int i11 = aVar.f15580j;
            PointF pointF = g6.f.f14641a;
            return (int) ((f10 * (i11 - i10)) + i10);
        }
        throw new IllegalStateException("Missing values for keyframe.");
    }
}
