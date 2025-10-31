package ol;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ol.a;

/* compiled from: NewOnboardingViewModel.kt */
/* loaded from: classes2.dex */
public final class k extends ms.j implements Function1<a.C0344a.c, CharSequence> {

    /* renamed from: a, reason: collision with root package name */
    public static final k f26664a = new k();

    public k() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final CharSequence invoke(a.C0344a.c cVar) {
        a.C0344a.c it = cVar;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getGaLabel();
    }
}
