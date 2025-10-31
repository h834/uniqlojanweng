package jn;

import android.content.DialogInterface;
import nn.a;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class c implements DialogInterface.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20463a;

    public /* synthetic */ c(int i10) {
        this.f20463a = i10;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        switch (this.f20463a) {
            case 0:
                ts.h<Object>[] hVarArr = e.A0;
                dialogInterface.dismiss();
                return;
            default:
                a.C0330a c0330a = nn.a.E0;
                dialogInterface.dismiss();
                return;
        }
    }
}
