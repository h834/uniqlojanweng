package co;

import android.content.DialogInterface;
import co.n;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class f implements DialogInterface.OnDismissListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7588a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n f7589b;

    public /* synthetic */ f(n nVar, int i10) {
        this.f7588a = i10;
        this.f7589b = nVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        int i10 = this.f7588a;
        n this$0 = this.f7589b;
        switch (i10) {
            case 0:
                n.a aVar = n.f7598u0;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                this$0.x0();
                return;
            default:
                n.a aVar2 = n.f7598u0;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                this$0.x0();
                return;
        }
    }
}
