package ft;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: Mutex.kt */
/* loaded from: classes2.dex */
public final class e extends ms.j implements Function1<Throwable, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f14487a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f14488b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(d dVar, Object obj) {
        super(1);
        this.f14487a = dVar;
        this.f14488b = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Throwable th2) {
        this.f14487a.b(this.f14488b);
        return Unit.f21786a;
    }
}
