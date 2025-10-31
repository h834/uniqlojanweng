package ft;

import ft.d;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: Mutex.kt */
/* loaded from: classes2.dex */
public final class b extends ms.j implements Function1<Throwable, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f14479a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d.a f14480b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(d dVar, d.a aVar) {
        super(1);
        this.f14479a = dVar;
        this.f14480b = aVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Throwable th2) {
        this.f14479a.b(this.f14480b.f14484b);
        return Unit.f21786a;
    }
}
