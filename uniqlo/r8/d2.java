package r8;

import kotlin.jvm.functions.Function0;

/* compiled from: ProductStylesDataManagerV1Impl.kt */
/* loaded from: classes.dex */
public final class d2 extends ms.j implements Function0<wq.b> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k2<Object> f29167a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f29168b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f29169c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f29170d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f29171e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f29172f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d2(int i10, k2 k2Var, String str, String str2, String str3, boolean z10) {
        super(0);
        this.f29167a = k2Var;
        this.f29168b = str;
        this.f29169c = str2;
        this.f29170d = str3;
        this.f29171e = i10;
        this.f29172f = z10;
    }

    @Override // kotlin.jvm.functions.Function0
    public final wq.b invoke() {
        return this.f29167a.d(this.f29168b, this.f29169c, this.f29171e, this.f29170d, this.f29172f);
    }
}
