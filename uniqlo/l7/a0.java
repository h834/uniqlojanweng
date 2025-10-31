package l7;

import kotlin.jvm.functions.Function0;

/* compiled from: AccountDataManagerV2Impl.kt */
/* loaded from: classes.dex */
public final class a0 extends ms.j implements Function0<wq.p<Object>> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e0<Object, Object> f22223a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f22224b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f22225c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f22226d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f22227e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Boolean f22228f;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f22229i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(e0<Object, Object> e0Var, String str, String str2, String str3, String str4, Boolean bool, boolean z10) {
        super(0);
        this.f22223a = e0Var;
        this.f22224b = str;
        this.f22225c = str2;
        this.f22226d = str3;
        this.f22227e = str4;
        this.f22228f = bool;
        this.f22229i = z10;
    }

    @Override // kotlin.jvm.functions.Function0
    public final wq.p<Object> invoke() {
        return this.f22223a.b(this.f22224b, this.f22225c, this.f22226d, this.f22227e, false, this.f22228f, this.f22229i);
    }
}
