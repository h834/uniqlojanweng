package r8;

import kotlin.jvm.functions.Function0;

/* compiled from: ProductDataManagerV1Impl.kt */
/* loaded from: classes.dex */
public final class k extends ms.j implements Function0<wq.b> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n<Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object> f29249a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f29250b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f29251c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f29252d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f29253e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(n<Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object> nVar, String str, String str2, boolean z10, String str3) {
        super(0);
        this.f29249a = nVar;
        this.f29250b = str;
        this.f29251c = str2;
        this.f29252d = z10;
        this.f29253e = str3;
    }

    @Override // kotlin.jvm.functions.Function0
    public final wq.b invoke() {
        return this.f29249a.I(this.f29250b, this.f29251c, this.f29253e, this.f29252d);
    }
}
