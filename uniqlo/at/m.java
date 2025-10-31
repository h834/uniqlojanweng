package at;

import bt.v;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import ws.o1;

/* compiled from: SafeCollector.common.kt */
/* loaded from: classes2.dex */
public final class m extends ms.j implements Function2<Integer, CoroutineContext.Element, Integer> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k<?> f6324a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(k<?> kVar) {
        super(2);
        this.f6324a = kVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Integer invoke(Integer num, CoroutineContext.Element element) {
        int i10;
        int intValue = num.intValue();
        CoroutineContext.Element element2 = element;
        CoroutineContext.b<?> key = element2.getKey();
        CoroutineContext.Element element3 = this.f6324a.f6317b.get(key);
        int i11 = o1.f34962n;
        if (key != o1.b.f34963a) {
            if (element2 != element3) {
                i10 = Integer.MIN_VALUE;
            } else {
                i10 = intValue + 1;
            }
            return Integer.valueOf(i10);
        }
        o1 o1Var = (o1) element3;
        o1 o1Var2 = (o1) element2;
        while (true) {
            if (o1Var2 == null) {
                o1Var2 = null;
                break;
            }
            if (o1Var2 == o1Var || !(o1Var2 instanceof v)) {
                break;
            }
            o1Var2 = o1Var2.getParent();
        }
        if (o1Var2 == o1Var) {
            if (o1Var != null) {
                intValue++;
            }
            return Integer.valueOf(intValue);
        }
        throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + o1Var2 + ", expected child of " + o1Var + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
    }
}
