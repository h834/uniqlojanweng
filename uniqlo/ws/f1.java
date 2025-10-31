package ws;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;

/* compiled from: Executors.kt */
/* loaded from: classes2.dex */
public final class f1 extends ms.j implements Function1<CoroutineContext.Element, g1> {

    /* renamed from: a, reason: collision with root package name */
    public static final f1 f34933a = new f1();

    public f1() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final g1 invoke(CoroutineContext.Element element) {
        CoroutineContext.Element element2 = element;
        if (element2 instanceof g1) {
            return (g1) element2;
        }
        return null;
    }
}
