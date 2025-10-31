package k8;

import kotlin.jvm.functions.Function0;

/* compiled from: MessageDataManagerImpl.kt */
/* loaded from: classes.dex */
public final class c extends ms.j implements Function0<wq.b> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j<Object> f20614a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f20615b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f20616c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(j<Object> jVar, boolean z10, String str) {
        super(0);
        this.f20614a = jVar;
        this.f20615b = z10;
        this.f20616c = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final wq.b invoke() {
        return this.f20614a.G0(this.f20616c, this.f20615b);
    }
}
