package k8;

import kotlin.jvm.functions.Function0;

/* compiled from: MessageDataManagerImpl.kt */
/* loaded from: classes.dex */
public final class i extends ms.j implements Function0<wq.b> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j<Object> f20631a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f20632b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f20633c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(j<Object> jVar, String str, String str2) {
        super(0);
        this.f20631a = jVar;
        this.f20632b = str;
        this.f20633c = str2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final wq.b invoke() {
        return this.f20631a.E0(this.f20632b, this.f20633c, false);
    }
}
