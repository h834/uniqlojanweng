package x8;

import kotlin.jvm.functions.Function0;

/* compiled from: StoreDataManagerImpl.kt */
/* loaded from: classes.dex */
public final class h extends ms.j implements Function0<wq.b> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i<Object, Object> f35187a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f35188b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f35189c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f35190d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i<Object, Object> iVar, String str, boolean z10, boolean z11) {
        super(0);
        this.f35187a = iVar;
        this.f35188b = str;
        this.f35189c = z10;
        this.f35190d = z11;
    }

    @Override // kotlin.jvm.functions.Function0
    public final wq.b invoke() {
        return this.f35187a.e(this.f35188b, this.f35189c, this.f35190d);
    }
}
