package co;

import android.content.DialogInterface;
import androidx.fragment.app.Fragment;
import co.n;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class h implements DialogInterface.OnDismissListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7592a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Fragment f7593b;

    public /* synthetic */ h(int i10, Fragment fragment) {
        this.f7592a = i10;
        this.f7593b = fragment;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        int i10 = this.f7592a;
        Fragment fragment = this.f7593b;
        switch (i10) {
            case 0:
                n this$0 = (n) fragment;
                n.a aVar = n.f7598u0;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                this$0.x0();
                return;
            case 1:
                n this$02 = (n) fragment;
                n.a aVar2 = n.f7598u0;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                this$02.x0();
                return;
            default:
                jn.e this$03 = (jn.e) fragment;
                ts.h<Object>[] hVarArr = jn.e.A0;
                Intrinsics.checkNotNullParameter(this$03, "this$0");
                this$03.A0();
                return;
        }
    }
}
