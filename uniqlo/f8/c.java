package f8;

import kotlin.jvm.functions.Function0;
import ms.j;

/* compiled from: IqDataManagerImpl.kt */
/* loaded from: classes.dex */
public final class c extends j implements Function0<wq.b> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e<Object> f13612a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f13613b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f13614c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(e<Object> eVar, String str, String str2) {
        super(0);
        this.f13612a = eVar;
        this.f13613b = str;
        this.f13614c = str2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final wq.b invoke() {
        return this.f13612a.d(this.f13613b, this.f13614c);
    }
}
