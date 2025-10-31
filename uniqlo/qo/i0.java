package qo;

import kotlin.jvm.internal.Intrinsics;
import net.cachapa.expandablelayout.ExpandableLayout;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class i0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28694a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ExpandableLayout f28695b;

    public /* synthetic */ i0(ExpandableLayout expandableLayout, int i10) {
        this.f28694a = i10;
        this.f28695b = expandableLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f28694a;
        ExpandableLayout this_apply = this.f28695b;
        switch (i10) {
            case 0:
                Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
                this_apply.b(true);
                return;
            case 1:
                int i11 = yo.g.h;
                Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
                this_apply.setExpanded(false);
                return;
            default:
                int i12 = zo.u.h;
                Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
                this_apply.setExpanded(false);
                return;
        }
    }
}
