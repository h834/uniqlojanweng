package j1;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import ys.j;

/* compiled from: SimpleActor.kt */
/* loaded from: classes.dex */
public final class m extends ms.j implements Function1<Throwable, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Function1<Throwable, Unit> f17570a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o<Object> f17571b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function2<Object, Throwable, Unit> f17572c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(q qVar, o oVar, r rVar) {
        super(1);
        this.f17570a = qVar;
        this.f17571b = oVar;
        this.f17572c = rVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Throwable th2) {
        Unit unit;
        Throwable th3 = th2;
        this.f17570a.invoke(th3);
        o<Object> oVar = this.f17571b;
        oVar.f17578c.h(th3);
        do {
            Object c10 = oVar.f17578c.c();
            unit = null;
            if (c10 instanceof j.b) {
                c10 = null;
            }
            if (c10 != null) {
                this.f17572c.invoke(c10, th3);
                unit = Unit.f21786a;
            }
        } while (unit != null);
        return Unit.f21786a;
    }
}
