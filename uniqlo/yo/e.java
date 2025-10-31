package yo;

import kotlin.jvm.internal.Intrinsics;
import net.cachapa.expandablelayout.ExpandableLayout;
import zo.q;
import zo.u;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class e implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37632a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ExpandableLayout f37633b;

    public /* synthetic */ e(ExpandableLayout expandableLayout, int i10) {
        this.f37632a = i10;
        this.f37633b = expandableLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f37632a;
        ExpandableLayout this_apply = this.f37633b;
        switch (i10) {
            case 0:
                Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
                this_apply.b(true);
                return;
            case 1:
                int i11 = q.f39202l;
                Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
                this_apply.b(true);
                return;
            default:
                int i12 = u.h;
                Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
                this_apply.b(true);
                return;
        }
    }
}
