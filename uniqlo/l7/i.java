package l7;

import kotlin.jvm.functions.Function0;

/* compiled from: AccountDataManagerV1Impl.kt */
/* loaded from: classes.dex */
public final class i extends ms.j implements Function0<wq.p<Object>> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p<Object, Object> f22274a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f22275b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f22276c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f22277d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f22278e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Boolean f22279f;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f22280i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(p<Object, Object> pVar, String str, String str2, String str3, String str4, Boolean bool, boolean z10) {
        super(0);
        this.f22274a = pVar;
        this.f22275b = str;
        this.f22276c = str2;
        this.f22277d = str3;
        this.f22278e = str4;
        this.f22279f = bool;
        this.f22280i = z10;
    }

    @Override // kotlin.jvm.functions.Function0
    public final wq.p<Object> invoke() {
        return this.f22274a.b(this.f22275b, this.f22276c, this.f22277d, this.f22278e, false, this.f22279f, this.f22280i);
    }
}
