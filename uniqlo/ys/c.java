package ys;

import bt.y;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: BufferedChannel.kt */
/* loaded from: classes2.dex */
public final class c extends ms.j implements Function1<Throwable, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f37775a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b<Object> f37776b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ et.f<?> f37777c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Object obj, b<Object> bVar, et.f<?> fVar) {
        super(1);
        this.f37775a = obj;
        this.f37776b = bVar;
        this.f37777c = fVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Throwable th2) {
        y yVar = e.f37789l;
        Object obj = this.f37775a;
        if (obj != yVar) {
            bt.j.a(this.f37776b.f37764b, obj, this.f37777c.getContext());
        }
        return Unit.f21786a;
    }
}
