package po;

import android.view.View;
import android.widget.LinearLayout;
import ij.io;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class n implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27805a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p f27806b;

    public /* synthetic */ n(p pVar, int i10) {
        this.f27805a = i10;
        this.f27806b = pVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f27805a;
        p this$0 = this.f27806b;
        switch (i10) {
            case 0:
                int i11 = p.D0;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                io ioVar = this$0.f27825w0;
                if (ioVar != null) {
                    LinearLayout productSearchListContainer = ioVar.L;
                    Intrinsics.checkNotNullExpressionValue(productSearchListContainer, "productSearchListContainer");
                    productSearchListContainer.setVisibility(8);
                    io ioVar2 = this$0.f27825w0;
                    if (ioVar2 != null) {
                        ioVar2.C.setVisibility(8);
                        return;
                    } else {
                        Intrinsics.k("binding");
                        throw null;
                    }
                }
                Intrinsics.k("binding");
                throw null;
            default:
                int i12 = p.D0;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                io ioVar3 = this$0.f27825w0;
                if (ioVar3 != null) {
                    View view = ioVar3.F.f15082e;
                    Intrinsics.checkNotNullExpressionValue(view, "getRoot(...)");
                    view.setVisibility(0);
                    return;
                }
                Intrinsics.k("binding");
                throw null;
        }
    }
}
