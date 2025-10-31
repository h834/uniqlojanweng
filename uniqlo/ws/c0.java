package ws;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;

/* compiled from: CoroutineContext.kt */
/* loaded from: classes2.dex */
public final class c0 extends ms.j implements Function2<Boolean, CoroutineContext.Element, Boolean> {

    /* renamed from: a, reason: collision with root package name */
    public static final c0 f34905a = new c0();

    public c0() {
        super(2);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Boolean invoke(Boolean bool, CoroutineContext.Element element) {
        boolean z10;
        CoroutineContext.Element element2 = element;
        if (!bool.booleanValue() && !(element2 instanceof a0)) {
            z10 = false;
        } else {
            z10 = true;
        }
        return Boolean.valueOf(z10);
    }
}
