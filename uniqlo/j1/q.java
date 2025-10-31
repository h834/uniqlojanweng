package j1;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: SingleProcessDataStore.kt */
/* loaded from: classes.dex */
public final class q extends ms.j implements Function1<Throwable, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p<Object> f17635a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(p<Object> pVar) {
        super(1);
        this.f17635a = pVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Throwable th2) {
        Throwable th3 = th2;
        if (th3 != null) {
            this.f17635a.h.setValue(new i(th3));
        }
        Object obj = p.f17581l;
        p<Object> pVar = this.f17635a;
        synchronized (obj) {
            p.f17580k.remove(pVar.d().getAbsolutePath());
        }
        return Unit.f21786a;
    }
}
