package ft;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: Semaphore.kt */
/* loaded from: classes2.dex */
public final class h extends ms.j implements Function1<Throwable, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f14491a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(j jVar) {
        super(1);
        this.f14491a = jVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Throwable th2) {
        this.f14491a.d();
        return Unit.f21786a;
    }
}
