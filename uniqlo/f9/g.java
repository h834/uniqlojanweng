package f9;

import com.fastretailing.design.widget.rangeview.SimpleRangeView;
import kotlin.jvm.functions.Function1;
import ms.j;

/* compiled from: SimpleRangeView.kt */
/* loaded from: classes.dex */
public final class g extends j implements Function1<Integer, Integer> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SimpleRangeView f13641a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(SimpleRangeView simpleRangeView) {
        super(1);
        this.f13641a = simpleRangeView;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Integer invoke(Integer num) {
        int intValue = num.intValue();
        ts.h<Object>[] hVarArr = SimpleRangeView.M0;
        return Integer.valueOf(this.f13641a.c(intValue));
    }
}
