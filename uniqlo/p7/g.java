package p7;

import kotlin.jvm.functions.Function0;

/* compiled from: BasketDataManagerV2Impl.kt */
/* loaded from: classes.dex */
public final class g extends ms.j implements Function0<wq.b> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e<Object> f27188a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f27189b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f27190c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(e<Object> eVar, String str, String str2) {
        super(0);
        this.f27188a = eVar;
        this.f27189b = str;
        this.f27190c = str2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final wq.b invoke() {
        return this.f27188a.f0(this.f27189b, this.f27190c, false);
    }
}
