package r8;

import kotlin.jvm.functions.Function0;

/* compiled from: ProductDataManagerV1Impl.kt */
/* loaded from: classes.dex */
public final class h extends ms.j implements Function0<wq.b> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n<Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object> f29214a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f29215b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f29216c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f29217d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(n<Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object> nVar, String str, boolean z10, String str2) {
        super(0);
        this.f29214a = nVar;
        this.f29215b = str;
        this.f29216c = z10;
        this.f29217d = str2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final wq.b invoke() {
        return this.f29214a.H(this.f29215b, this.f29217d, this.f29216c);
    }
}
