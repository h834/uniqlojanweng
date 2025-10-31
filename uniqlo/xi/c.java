package xi;

import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import wi.a;

/* compiled from: CurrentTabHistoryController.kt */
/* loaded from: classes2.dex */
public final class c extends a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(@NotNull a.C0500a fragNavPopController) {
        super(fragNavPopController);
        Intrinsics.checkNotNullParameter(fragNavPopController, "fragNavPopController");
    }

    @Override // xi.e
    public final void c(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @Override // xi.e
    public final boolean d(wi.d dVar) {
        if (this.f35745a.a(1, dVar) > 0) {
            return true;
        }
        return false;
    }

    @Override // xi.e
    public final void a(int i10) {
    }

    @Override // xi.e
    public final void b(Bundle bundle) {
    }
}
