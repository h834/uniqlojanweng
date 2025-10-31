package p9;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import co.n;
import com.uniqlo.ja.catalogue.view.mobile.home.HomeActivity;
import in.l;
import java.io.Serializable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class j0 implements DialogInterface.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27271a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f27272b;

    public /* synthetic */ j0(Object obj, int i10) {
        this.f27271a = i10;
        this.f27272b = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        Serializable serializable;
        androidx.fragment.app.v s10;
        int i11 = this.f27271a;
        Object obj = this.f27272b;
        switch (i11) {
            case 0:
                k0 this$0 = (k0) obj;
                int i12 = k0.f27273v0;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                this$0.f0().startActivityForResult(new Intent("android.settings.SECURITY_SETTINGS"), 0);
                return;
            case 1:
                xm.a this$02 = (xm.a) obj;
                int i13 = xm.a.f36226x0;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                this$02.f36228w0.invoke();
                return;
            case 2:
                in.l this$03 = (in.l) obj;
                l.a aVar = in.l.f17127l0;
                Intrinsics.checkNotNullParameter(this$03, "this$0");
                this$03.u0().f32648q.m1();
                return;
            case 3:
                HomeActivity this$04 = (HomeActivity) obj;
                int i14 = HomeActivity.O;
                Intrinsics.checkNotNullParameter(this$04, "this$0");
                this$04.finish();
                return;
            case 4:
                Function0 onClickOK = (Function0) obj;
                n.a aVar2 = co.n.f7598u0;
                Intrinsics.checkNotNullParameter(onClickOK, "$onClickOK");
                dialogInterface.dismiss();
                onClickOK.invoke();
                return;
            default:
                ep.g this$05 = (ep.g) obj;
                int i15 = ep.g.f13350v0;
                Intrinsics.checkNotNullParameter(this$05, "this$0");
                Bundle bundle = this$05.f3302i;
                if (bundle != null && (serializable = bundle.getSerializable("action_key")) != null && serializable == ep.f.BACK && (s10 = this$05.s()) != null) {
                    s10.onBackPressed();
                    return;
                }
                return;
        }
    }
}
