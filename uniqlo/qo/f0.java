package qo;

import kotlin.jvm.internal.Intrinsics;
import net.cachapa.expandablelayout.ExpandableLayout;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class f0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28658a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ExpandableLayout f28659b;

    public /* synthetic */ f0(ExpandableLayout expandableLayout, int i10) {
        this.f28658a = i10;
        this.f28659b = expandableLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f28658a;
        ExpandableLayout this_apply = this.f28659b;
        switch (i10) {
            case 0:
                Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
                this_apply.b(true);
                return;
            case 1:
                int i11 = w0.f28774k;
                Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
                this_apply.b(true);
                return;
            default:
                int i12 = yo.d.f37629k;
                Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
                this_apply.b(true);
                return;
        }
    }
}
