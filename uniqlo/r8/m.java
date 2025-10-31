package r8;

import kotlin.jvm.functions.Function0;

/* compiled from: ProductDataManagerV1Impl.kt */
/* loaded from: classes.dex */
public final class m extends ms.j implements Function0<wq.b> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n<Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object> f29271a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f29272b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f29273c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f29274d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f29275e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(n<Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object> nVar, String str, String str2, boolean z10, String str3) {
        super(0);
        this.f29271a = nVar;
        this.f29272b = str;
        this.f29273c = str2;
        this.f29274d = z10;
        this.f29275e = str3;
    }

    @Override // kotlin.jvm.functions.Function0
    public final wq.b invoke() {
        return this.f29271a.F(this.f29272b, this.f29273c, this.f29275e, this.f29274d);
    }
}
