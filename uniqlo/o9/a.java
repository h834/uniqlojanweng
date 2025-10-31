package o9;

import android.content.DialogInterface;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class a implements DialogInterface.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25726a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function0 f25727b;

    public /* synthetic */ a(int i10, Function0 function0) {
        this.f25726a = i10;
        this.f25727b = function0;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        int i11 = this.f25726a;
        Function0 onClickNoAction = this.f25727b;
        switch (i11) {
            case 0:
                int i12 = k.f25739w0;
                Intrinsics.checkNotNullParameter(onClickNoAction, "$onClickOkAction");
                onClickNoAction.invoke();
                return;
            default:
                int i13 = k.f25739w0;
                Intrinsics.checkNotNullParameter(onClickNoAction, "$onClickNoAction");
                onClickNoAction.invoke();
                return;
        }
    }
}
