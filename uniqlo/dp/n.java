package dp;

import an.o1;
import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.v;
import cl.b0;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.android.play.core.common.PlayCoreDialogWrapperActivity;
import hj.a;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import lj.o0;

/* compiled from: NewWebLoginFragment.kt */
/* loaded from: classes2.dex */
public final class n extends ms.j implements Function1<o1, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a.C0211a f12236a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m f12237b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(a.C0211a c0211a, m mVar) {
        super(1);
        this.f12236a = c0211a;
        this.f12237b = mVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(o1 o1Var) {
        String str;
        sd.a aVar;
        Task task;
        a.C0211a.d b9;
        a.C0211a.C0212a a10;
        a.C0211a c0211a = this.f12236a;
        a.C0211a.b a11 = c0211a.a();
        if (a11 != null && (b9 = a11.b()) != null && (a10 = b9.a()) != null) {
            str = a10.a();
        } else {
            str = null;
        }
        boolean f10 = o0.f(str);
        boolean z10 = false;
        vt.a.f33658a.a(a0.a.k("WebView::purchaseCompleted : ", c0211a.e()), new Object[0]);
        if (!Intrinsics.a(c0211a.e(), "PAYPAY") && !Intrinsics.a(c0211a.e(), "D_PAY") && !Intrinsics.a(c0211a.e(), "GO_PAY")) {
            m mVar = this.f12237b;
            if (f10) {
                b0 b0Var = mVar.P0;
                if (b0Var != null) {
                    if (b0Var.Z) {
                        Context u = mVar.u();
                        int i10 = 1;
                        if (u != null && !lj.i.h(lj.i.a(u))) {
                            z10 = true;
                        }
                        if (!z10 && (aVar = mVar.T0) != null) {
                            sd.e eVar = mVar.S0;
                            if (eVar != null) {
                                v f02 = mVar.f0();
                                if (aVar.b()) {
                                    task = Tasks.forResult(null);
                                } else {
                                    Intent intent = new Intent(f02, (Class<?>) PlayCoreDialogWrapperActivity.class);
                                    intent.putExtra("confirmation_intent", aVar.a());
                                    intent.putExtra("window_flags", f02.getWindow().getDecorView().getWindowSystemUiVisibility());
                                    TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                                    intent.putExtra("result_receiver", new sd.d(eVar.f30707b, taskCompletionSource));
                                    f02.startActivity(intent);
                                    task = taskCompletionSource.getTask();
                                }
                                task.addOnCompleteListener(new a1.d(mVar, i10));
                            } else {
                                Intrinsics.k("manager");
                                throw null;
                            }
                        }
                    }
                } else {
                    Intrinsics.k("viewModel");
                    throw null;
                }
            } else {
                int i11 = m.X0;
                mVar.getClass();
            }
        }
        return Unit.f21786a;
    }
}
