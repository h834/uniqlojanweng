package p7;

import kotlin.jvm.functions.Function0;

/* compiled from: BasketDataManagerV1Impl.kt */
/* loaded from: classes.dex */
public final class d extends ms.j implements Function0<wq.b> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b<Object> f27163a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f27164b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f27165c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f27166d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(b<Object> bVar, String str, String str2, boolean z10) {
        super(0);
        this.f27163a = bVar;
        this.f27164b = str;
        this.f27165c = str2;
        this.f27166d = z10;
    }

    @Override // kotlin.jvm.functions.Function0
    public final wq.b invoke() {
        return this.f27163a.f0(this.f27164b, this.f27165c, this.f27166d);
    }
}
