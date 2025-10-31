package pm;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StoreListViewModel.kt */
/* loaded from: classes2.dex */
public final class m0 extends ms.j implements Function1<gk.z, CharSequence> {

    /* renamed from: a, reason: collision with root package name */
    public static final m0 f27687a = new m0();

    public m0() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final CharSequence invoke(gk.z zVar) {
        gk.z it = zVar;
        Intrinsics.checkNotNullParameter(it, "it");
        return String.valueOf(it.getRawValue());
    }
}
