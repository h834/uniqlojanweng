package h9;

import kotlin.jvm.functions.Function0;

/* compiled from: PaymentDataManager.kt */
/* loaded from: classes.dex */
public final class o0 extends ms.j implements Function0<wq.p<k9.a0>> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f15687a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f15688b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(q qVar, String str) {
        super(0);
        this.f15687a = qVar;
        this.f15688b = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final wq.p<k9.a0> invoke() {
        return this.f15687a.E(this.f15688b, false);
    }
}
