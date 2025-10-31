package po;

import android.view.View;
import ij.io;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class o implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27807a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p f27808b;

    public /* synthetic */ o(p pVar, int i10) {
        this.f27807a = i10;
        this.f27808b = pVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f27807a;
        p this$0 = this.f27808b;
        switch (i10) {
            case 0:
                int i11 = p.D0;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                io ioVar = this$0.f27825w0;
                if (ioVar != null) {
                    View view = ioVar.F.f15082e;
                    Intrinsics.checkNotNullExpressionValue(view, "getRoot(...)");
                    view.setVisibility(0);
                    return;
                }
                Intrinsics.k("binding");
                throw null;
            default:
                int i12 = p.D0;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                io ioVar2 = this$0.f27825w0;
                if (ioVar2 != null) {
                    ioVar2.K.e0(0);
                    return;
                } else {
                    Intrinsics.k("binding");
                    throw null;
                }
        }
    }
}
