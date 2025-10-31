package g5;

import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: ListenableFuture.kt */
/* loaded from: classes.dex */
public final class j extends ms.j implements Function1<Throwable, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k<Object> f14610a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(k<Object> kVar) {
        super(1);
        this.f14610a = kVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Throwable th2) {
        Throwable th3 = th2;
        k<Object> kVar = this.f14610a;
        if (th3 == null) {
            if (!kVar.f14612b.isDone()) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
        } else if (th3 instanceof CancellationException) {
            kVar.f14612b.cancel(true);
        } else {
            r5.c<Object> cVar = kVar.f14612b;
            Throwable cause = th3.getCause();
            if (cause != null) {
                th3 = cause;
            }
            cVar.j(th3);
        }
        return Unit.f21786a;
    }
}
