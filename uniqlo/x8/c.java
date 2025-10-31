package x8;

import kotlin.jvm.functions.Function0;

/* compiled from: StoreDataManagerImpl.kt */
/* loaded from: classes.dex */
public final class c extends ms.j implements Function0<wq.p<String>> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i<Object, Object> f35178a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f35179b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f35180c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f35181d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(i<Object, Object> iVar, String str, boolean z10, boolean z11) {
        super(0);
        this.f35178a = iVar;
        this.f35179b = str;
        this.f35180c = z10;
        this.f35181d = z11;
    }

    @Override // kotlin.jvm.functions.Function0
    public final wq.p<String> invoke() {
        return this.f35178a.c(this.f35179b, this.f35180c, this.f35181d);
    }
}
