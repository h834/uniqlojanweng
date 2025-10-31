package x8;

import kotlin.jvm.functions.Function0;

/* compiled from: StoreDataManagerImpl.kt */
/* loaded from: classes.dex */
public final class f extends ms.j implements Function0<wq.b> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i<Object, Object> f35184a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f35185b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(i<Object, Object> iVar, boolean z10) {
        super(0);
        this.f35184a = iVar;
        this.f35185b = z10;
    }

    @Override // kotlin.jvm.functions.Function0
    public final wq.b invoke() {
        return this.f35184a.b(this.f35185b);
    }
}
