package o9;

import android.content.DialogInterface;
import co.n;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import wj.y;
import zr.b0;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class c implements DialogInterface.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25729a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f25730b;

    public /* synthetic */ c(Object obj, int i10) {
        this.f25729a = i10;
        this.f25730b = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        Function0<Unit> function0;
        int i11 = this.f25729a;
        Object obj = this.f25730b;
        switch (i11) {
            case 0:
                Function0 onClickYesAction = (Function0) obj;
                int i12 = k.f25739w0;
                Intrinsics.checkNotNullParameter(onClickYesAction, "$onClickYesAction");
                onClickYesAction.invoke();
                return;
            case 1:
                xm.a this$0 = (xm.a) obj;
                int i13 = xm.a.f36226x0;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                this$0.f36227v0.invoke();
                return;
            case 2:
                jn.e this$02 = (jn.e) obj;
                ts.h<Object>[] hVarArr = jn.e.A0;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                y yVar = this$02.f20467u0;
                if (yVar != null) {
                    yVar.f34351q.s4();
                    return;
                } else {
                    Intrinsics.k("viewModel");
                    throw null;
                }
            case 3:
                ln.j this$03 = (ln.j) obj;
                int i14 = ln.j.f22667o0;
                Intrinsics.checkNotNullParameter(this$03, "this$0");
                ak.m mVar = this$03.f22673l0;
                if (mVar != null) {
                    mVar.x(this$03.s0());
                    return;
                } else {
                    Intrinsics.k("viewModel");
                    throw null;
                }
            case 4:
                co.n this$04 = (co.n) obj;
                n.a aVar = co.n.f7598u0;
                Intrinsics.checkNotNullParameter(this$04, "this$0");
                tl.j jVar = this$04.f7606m0;
                if (jVar != null) {
                    tr.a<List<tl.a>> aVar2 = jVar.f31747x;
                    List<tl.a> F = aVar2.F();
                    if (F != null) {
                        jVar.f31740p.a1(F, true);
                    }
                    aVar2.c(b0.f39229a);
                    return;
                }
                Intrinsics.k("viewModel");
                throw null;
            default:
                gk.n it = (gk.n) obj;
                Intrinsics.checkNotNullParameter(it, "$it");
                gk.o oVar = it.f14839e;
                if (oVar != null && (function0 = oVar.f14845d) != null) {
                    function0.invoke();
                    return;
                }
                return;
        }
    }
}
