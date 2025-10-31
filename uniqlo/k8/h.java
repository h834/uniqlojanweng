package k8;

import kotlin.jvm.functions.Function0;

/* compiled from: MessageDataManagerImpl.kt */
/* loaded from: classes.dex */
public final class h extends ms.j implements Function0<wq.b> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j<Object> f20626a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f20627b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Integer f20628c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Integer f20629d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f20630e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(j<Object> jVar, String str, Integer num, Integer num2, String str2) {
        super(0);
        this.f20626a = jVar;
        this.f20627b = str;
        this.f20628c = num;
        this.f20629d = num2;
        this.f20630e = str2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final wq.b invoke() {
        return this.f20626a.J0(this.f20627b, this.f20628c, this.f20629d, false, this.f20630e);
    }
}
