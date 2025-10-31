package i8;

import kotlin.jvm.functions.Function0;
import ms.j;

/* compiled from: LoginDataManagerImpl.kt */
/* loaded from: classes.dex */
public final class c extends j implements Function0<wq.b> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d<Object> f16941a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f16942b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f16943c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d<Object> dVar, String str, String str2) {
        super(0);
        this.f16941a = dVar;
        this.f16942b = str;
        this.f16943c = str2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final wq.b invoke() {
        return this.f16941a.a(this.f16942b, this.f16943c);
    }
}
