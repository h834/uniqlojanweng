package o9;

import android.content.DialogInterface;
import co.n;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class b implements DialogInterface.OnShowListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25728a;

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        switch (this.f25728a) {
            case 0:
                int i10 = k.f25739w0;
                Intrinsics.c(dialogInterface);
                y9.a.a(dialogInterface);
                return;
            case 1:
                int i11 = k.f25739w0;
                Intrinsics.c(dialogInterface);
                y9.a.a(dialogInterface);
                Intrinsics.checkNotNullParameter(dialogInterface, "<this>");
                if (dialogInterface instanceof androidx.appcompat.app.b) {
                    ((androidx.appcompat.app.b) dialogInterface).e(-2).setAllCaps(false);
                    return;
                }
                return;
            case 2:
                n.a aVar = co.n.f7598u0;
                Intrinsics.c(dialogInterface);
                an.p.d(dialogInterface);
                an.p.c(dialogInterface);
                return;
            default:
                n.a aVar2 = co.n.f7598u0;
                Intrinsics.c(dialogInterface);
                an.p.d(dialogInterface);
                an.p.c(dialogInterface);
                return;
        }
    }
}
