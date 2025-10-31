package wl;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: BodygramMySizeAssistUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class g<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f34486a;

    public g(j jVar) {
        this.f34486a = jVar;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        xl.l response = (xl.l) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        String str = response.f35964d;
        j jVar = this.f34486a;
        gk.a.G5(jVar, jVar.f34714i.c0(str), null, 3);
        return Boolean.valueOf(Intrinsics.a(response.f35963c, "SUPPORTED"));
    }
}
