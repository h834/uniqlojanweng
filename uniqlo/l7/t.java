package l7;

import kotlin.jvm.functions.Function0;

/* compiled from: AccountDataManagerV2Impl.kt */
/* loaded from: classes.dex */
public final class t extends ms.j implements Function0<wq.b> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e0<Object, Object> f22313a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f22314b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f22315c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f22316d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(e0<Object, Object> e0Var, boolean z10, boolean z11, boolean z12) {
        super(0);
        this.f22313a = e0Var;
        this.f22314b = z10;
        this.f22315c = z11;
        this.f22316d = z12;
    }

    @Override // kotlin.jvm.functions.Function0
    public final wq.b invoke() {
        return this.f22313a.d(false, this.f22314b, this.f22315c, this.f22316d);
    }
}
