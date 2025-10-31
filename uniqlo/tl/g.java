package tl;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: StoreModeUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class g extends ms.j implements Function0<Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f31736a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f31737b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(d dVar, String str) {
        super(0);
        this.f31736a = dVar;
        this.f31737b = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        this.f31736a.e3(this.f31737b);
        return Unit.f21786a;
    }
}
