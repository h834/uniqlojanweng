package o9;

import android.content.DialogInterface;
import ar.a;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import nn.a;
import u9.c1;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class e implements DialogInterface.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25732a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f25733b;

    public /* synthetic */ e(Object obj, int i10) {
        this.f25732a = i10;
        this.f25733b = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        int i11 = this.f25732a;
        Object obj = this.f25733b;
        switch (i11) {
            case 0:
                Function0 onClickYesAction = (Function0) obj;
                int i12 = k.f25739w0;
                Intrinsics.checkNotNullParameter(onClickYesAction, "$onClickYesAction");
                onClickYesAction.invoke();
                return;
            case 1:
                c1 this$0 = (c1) obj;
                int i13 = c1.f32369y0;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                this$0.f32372x0 = i10;
                return;
            default:
                nn.a this$02 = (nn.a) obj;
                a.C0330a c0330a = nn.a.E0;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                jk.w wVar = this$02.f24535w0;
                if (wVar != null) {
                    ArrayList<String> memberCouponIdList = this$02.A0;
                    if (memberCouponIdList != null) {
                        Intrinsics.checkNotNullParameter(memberCouponIdList, "memberCouponIdList");
                        dr.o z02 = wVar.f20382p.z0(memberCouponIdList);
                        jk.q qVar = new jk.q(wVar);
                        a.i iVar = ar.a.f6229d;
                        a.h hVar = ar.a.f6228c;
                        xq.b m4 = z02.h(qVar, iVar, hVar, hVar).m();
                        Intrinsics.checkNotNullExpressionValue(m4, "subscribe(...)");
                        or.a.a(m4, wVar.f29715i);
                        return;
                    }
                    Intrinsics.k("couponMemberIds");
                    throw null;
                }
                Intrinsics.k("parentViewModel");
                throw null;
        }
    }
}
