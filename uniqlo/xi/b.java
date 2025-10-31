package xi;

import android.os.Bundle;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import wi.a;

/* compiled from: CollectionFragNavTabHistoryController.kt */
/* loaded from: classes2.dex */
public abstract class b extends a {

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final wi.c f35746b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(@NotNull a.C0500a fragNavPopController, @NotNull wi.c fragNavSwitchController) {
        super(fragNavPopController);
        Intrinsics.checkNotNullParameter(fragNavPopController, "fragNavPopController");
        Intrinsics.checkNotNullParameter(fragNavSwitchController, "fragNavSwitchController");
        this.f35746b = fragNavSwitchController;
    }

    @Override // xi.e
    public final void b(Bundle bundle) {
        ArrayList<Integer> integerArrayList;
        if (bundle != null && (integerArrayList = bundle.getIntegerArrayList("EXTRA_STACK_HISTORY")) != null) {
            h(integerArrayList);
        }
    }

    @Override // xi.e
    public final void c(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        ArrayList<Integer> g4 = g();
        if (g4.isEmpty()) {
            return;
        }
        outState.putIntegerArrayList("EXTRA_STACK_HISTORY", g4);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0027 A[EDGE_INSN: B:12:0x0027->B:9:0x0027 BREAK  A[LOOP:0: B:2:0x0004->B:11:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0025 A[ADDED_TO_REGION] */
    @Override // xi.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(wi.d dVar) {
        boolean z10;
        int i10 = 1;
        boolean z11 = false;
        do {
            int a10 = this.f35745a.a(i10, dVar);
            if (a10 > 0) {
                i10 -= a10;
            } else if (f() > 1) {
                this.f35746b.a(e());
                i10--;
            } else {
                z10 = false;
                if (i10 > 0) {
                    break;
                }
            }
            z11 = true;
            z10 = true;
            if (i10 > 0) {
            }
        } while (z10);
        return z11;
    }

    public abstract int e();

    public abstract int f();

    @NotNull
    public abstract ArrayList<Integer> g();

    public abstract void h(@NotNull ArrayList<Integer> arrayList);
}
