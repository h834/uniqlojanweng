package x5;

import aj.t;
import java.util.List;

/* compiled from: ColorKeyframeAnimation.java */
/* loaded from: classes.dex */
public final class b extends f<Integer> {
    public b(List<h6.a<Integer>> list) {
        super(list);
    }

    @Override // x5.a
    public final Object g(h6.a aVar, float f10) {
        return Integer.valueOf(k(aVar, f10));
    }

    public final int k(h6.a<Integer> aVar, float f10) {
        Integer num = aVar.f15573b;
        if (num != null && aVar.f15574c != null) {
            int intValue = num.intValue();
            int intValue2 = aVar.f15574c.intValue();
            h6.c cVar = this.f35137e;
            if (cVar != null) {
                aVar.f15577f.floatValue();
                Integer valueOf = Integer.valueOf(intValue);
                Integer valueOf2 = Integer.valueOf(intValue2);
                e();
                Integer num2 = (Integer) cVar.d(valueOf, valueOf2);
                if (num2 != null) {
                    return num2.intValue();
                }
            }
            return t.L(g6.f.b(f10, 0.0f, 1.0f), intValue, intValue2);
        }
        throw new IllegalStateException("Missing values for keyframe.");
    }
}
