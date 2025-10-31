package bt;

import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;

/* compiled from: OnUndeliveredElement.kt */
/* loaded from: classes2.dex */
public final class r extends ms.j implements Function1<Throwable, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Function1<Object, Unit> f7002a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7003b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ CoroutineContext f7004c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(Function1<Object, Unit> function1, Object obj, CoroutineContext coroutineContext) {
        super(1);
        this.f7002a = function1;
        this.f7003b = obj;
        this.f7004c = coroutineContext;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Throwable th2) {
        j.a(this.f7002a, this.f7003b, this.f7004c);
        return Unit.f21786a;
    }
}
