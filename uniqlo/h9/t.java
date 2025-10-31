package h9;

import kotlin.jvm.functions.Function0;

/* compiled from: PaymentDataManager.kt */
/* loaded from: classes.dex */
public final class t extends ms.j implements Function0<wq.b> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f15731a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n9.c f15732b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f15733c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(q qVar, n9.c cVar, String str) {
        super(0);
        this.f15731a = qVar;
        this.f15732b = cVar;
        this.f15733c = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final wq.b invoke() {
        return this.f15731a.e(this.f15732b, this.f15733c, false);
    }
}
