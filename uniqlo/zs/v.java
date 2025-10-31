package zs;

import org.jetbrains.annotations.NotNull;

/* compiled from: Share.kt */
@es.e(c = "kotlinx.coroutines.flow.SubscribedFlowCollector", f = "Share.kt", l = {419, 423}, m = "onSubscription")
/* loaded from: classes2.dex */
public final class v extends es.c {

    /* renamed from: a, reason: collision with root package name */
    public w f39341a;

    /* renamed from: b, reason: collision with root package name */
    public at.k f39342b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f39343c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w<Object> f39344d;

    /* renamed from: e, reason: collision with root package name */
    public int f39345e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(w<Object> wVar, cs.a<? super v> aVar) {
        super(aVar);
        this.f39344d = wVar;
    }

    @Override // es.a
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f39343c = obj;
        this.f39345e |= Integer.MIN_VALUE;
        return this.f39344d.a(this);
    }
}
