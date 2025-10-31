package v8;

import kotlin.jvm.functions.Function0;

/* compiled from: SearchDataManagerV1Impl.kt */
/* loaded from: classes.dex */
public final class d extends ms.j implements Function0<wq.b> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b<Object, Object, Object, Object> f33112a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f33113b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f33114c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f33115d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f33116e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(b<Object, Object, Object, Object> bVar, String str, int i10, String str2, boolean z10) {
        super(0);
        this.f33112a = bVar;
        this.f33113b = str;
        this.f33114c = i10;
        this.f33115d = str2;
        this.f33116e = z10;
    }

    @Override // kotlin.jvm.functions.Function0
    public final wq.b invoke() {
        return this.f33112a.I0(this.f33114c, this.f33113b, this.f33115d, this.f33116e);
    }
}
