package zm;

import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StartupUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class v<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f39117a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f39118b;

    public v(e eVar, String str) {
        this.f39117a = str;
        this.f39118b = eVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yq.j
    public final Object apply(Object obj) {
        Pair pair = (Pair) obj;
        Intrinsics.checkNotNullParameter(pair, "<name for destructuring parameter 0>");
        boolean booleanValue = ((Boolean) pair.f21784a).booleanValue();
        String str = (String) pair.f21785b;
        boolean z10 = false;
        vt.a.f33658a.a("12 issue: registered " + booleanValue, new Object[0]);
        if (booleanValue) {
            Intrinsics.c(str);
            if (str.length() > 0) {
                z10 = true;
            }
            if (!z10 || Intrinsics.a(str, this.f39117a)) {
                return dr.f.f12276a;
            }
        }
        e eVar = this.f39118b;
        ir.k C = eVar.f39081n.C();
        u uVar = new u(eVar);
        C.getClass();
        return new ir.i(C, uVar);
    }
}
