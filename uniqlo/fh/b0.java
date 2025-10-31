package fh;

import org.jetbrains.annotations.NotNull;

/* compiled from: SessionFirelogPublisher.kt */
@es.e(c = "com.google.firebase.sessions.SessionFirelogPublisherImpl", f = "SessionFirelogPublisher.kt", l = {94}, m = "shouldLogSession")
/* loaded from: classes2.dex */
public final class b0 extends es.c {

    /* renamed from: a, reason: collision with root package name */
    public a0 f13859a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f13860b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a0 f13861c;

    /* renamed from: d, reason: collision with root package name */
    public int f13862d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(a0 a0Var, cs.a<? super b0> aVar) {
        super(aVar);
        this.f13861c = a0Var;
    }

    @Override // es.a
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f13860b = obj;
        this.f13862d |= Integer.MIN_VALUE;
        return a0.b(this.f13861c, this);
    }
}
