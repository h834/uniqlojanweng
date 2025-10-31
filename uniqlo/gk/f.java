package gk;

import java.util.List;
import kk.a;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BaseUseCase.kt */
/* loaded from: classes2.dex */
public final class f implements yq.k, dagger.android.a, yq.j {

    /* renamed from: a, reason: collision with root package name */
    public static final f f14819a = new f();

    /* renamed from: b, reason: collision with root package name */
    public static final f f14820b = new f();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yq.j
    public Object apply(Object obj) {
        yr.l lVar = (yr.l) obj;
        Intrinsics.checkNotNullParameter(lVar, "<name for destructuring parameter 0>");
        kk.a aVar = (kk.a) lVar.f37747a;
        String memberId = (String) lVar.f37748b;
        tj.a aVar2 = (tj.a) lVar.f37749c;
        List<a.b> items = aVar.f21417b;
        Intrinsics.checkNotNullParameter(memberId, "memberId");
        Intrinsics.checkNotNullParameter(items, "items");
        return new Pair(new kk.a(memberId, items), Boolean.valueOf(aVar2.f31711c));
    }

    @Override // dagger.android.a
    public /* bridge */ /* synthetic */ void f(Object obj) {
    }

    @Override // yq.k
    public boolean test(Object obj) {
        return ((Boolean) obj).booleanValue();
    }
}
