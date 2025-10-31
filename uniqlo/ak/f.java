package ak;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.n;

/* compiled from: CategoryViewModel.kt */
/* loaded from: classes2.dex */
public final class f extends ms.j implements Function1<em.a, Boolean> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f1166a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(String str) {
        super(1);
        this.f1166a = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(em.a aVar) {
        em.a it = aVar;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(n.j(it.f13285b, this.f1166a, true));
    }
}
