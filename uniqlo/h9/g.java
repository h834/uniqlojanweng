package h9;

import android.content.SharedPreferences;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class g implements yq.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15651a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f15652b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q f15653c;

    public /* synthetic */ g(q qVar) {
        this.f15651a = 1;
        this.f15652b = false;
        this.f15653c = qVar;
    }

    @Override // yq.a
    public final void run() {
        int i10 = this.f15651a;
        boolean z10 = this.f15652b;
        q this$0 = this.f15653c;
        switch (i10) {
            case 0:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                s0 s0Var = this$0.f15698i;
                if (s0Var != null) {
                    SharedPreferences sharedPreferences = s0Var.f15730a;
                    if (sharedPreferences != null) {
                        sharedPreferences.edit().putBoolean("sms_auth_completed", z10).apply();
                        this$0.J();
                        return;
                    } else {
                        Intrinsics.k("sharedPreferences");
                        throw null;
                    }
                }
                Intrinsics.k("local");
                throw null;
            default:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                vt.a.f33658a.a("[PaymentDataManager] putLoginStatus status = " + z10, new Object[0]);
                tr.a<Boolean> aVar = this$0.f15708s;
                if (aVar != null) {
                    aVar.c(Boolean.valueOf(z10));
                    return;
                } else {
                    Intrinsics.k("loginSubject");
                    throw null;
                }
        }
    }

    public /* synthetic */ g(q qVar, boolean z10) {
        this.f15651a = 0;
        this.f15653c = qVar;
        this.f15652b = z10;
    }
}
