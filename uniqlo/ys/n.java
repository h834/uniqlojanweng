package ys;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import yr.h;

/* compiled from: Produce.kt */
/* loaded from: classes2.dex */
public final class n extends ms.j implements Function1<Throwable, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ws.l<Unit> f37811a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(ws.m mVar) {
        super(1);
        this.f37811a = mVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Throwable th2) {
        h.a aVar = yr.h.f37737b;
        Unit unit = Unit.f21786a;
        this.f37811a.resumeWith(unit);
        return unit;
    }
}
