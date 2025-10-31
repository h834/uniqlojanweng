package ft;

import ft.d;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: Mutex.kt */
/* loaded from: classes2.dex */
public final class c extends ms.j implements Function1<Throwable, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f14481a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d.a f14482b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d dVar, d.a aVar) {
        super(1);
        this.f14481a = dVar;
        this.f14482b = aVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Throwable th2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = d.h;
        d.a aVar = this.f14482b;
        Object obj = aVar.f14484b;
        d dVar = this.f14481a;
        atomicReferenceFieldUpdater.set(dVar, obj);
        dVar.b(aVar.f14484b);
        return Unit.f21786a;
    }
}
