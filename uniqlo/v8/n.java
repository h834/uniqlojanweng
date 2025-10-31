package v8;

import kotlin.jvm.functions.Function0;

/* compiled from: SearchDataManagerV2Impl.kt */
/* loaded from: classes.dex */
public final class n extends ms.j implements Function0<wq.b> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l<Object, Object, Object, Object> f33176a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f33177b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f33178c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f33179d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(l<Object, Object, Object, Object> lVar, String str, int i10, String str2) {
        super(0);
        this.f33176a = lVar;
        this.f33177b = str;
        this.f33178c = i10;
        this.f33179d = str2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final wq.b invoke() {
        return this.f33176a.I0(this.f33178c, this.f33177b, this.f33179d, false);
    }
}
