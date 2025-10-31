package h9;

import kotlin.jvm.functions.Function0;

/* compiled from: PaymentDataManager.kt */
/* loaded from: classes.dex */
public final class p extends ms.j implements Function0<wq.b> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f15689a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(q qVar) {
        super(0);
        this.f15689a = qVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final wq.b invoke() {
        q qVar = this.f15689a;
        return w7.s.a(qVar.f15692b.a(), qVar.f15691a, false, new p(qVar));
    }
}
