package yo;

import kotlin.jvm.internal.Intrinsics;
import net.cachapa.expandablelayout.ExpandableLayout;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class f implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37634a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ExpandableLayout f37635b;

    public /* synthetic */ f(ExpandableLayout expandableLayout, int i10) {
        this.f37634a = i10;
        this.f37635b = expandableLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f37634a;
        ExpandableLayout this_apply = this.f37635b;
        switch (i10) {
            case 0:
                Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
                this_apply.b(true);
                return;
            default:
                int i11 = ap.p.f6218k;
                Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
                this_apply.b(true);
                return;
        }
    }
}
