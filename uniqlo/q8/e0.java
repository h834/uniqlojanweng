package q8;

import android.content.SharedPreferences;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class e0 implements yq.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28195a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f28196b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f28197c;

    public /* synthetic */ e0(Object obj, int i10, long j10) {
        this.f28195a = i10;
        this.f28197c = obj;
        this.f28196b = j10;
    }

    @Override // yq.a
    public final void run() {
        int i10 = this.f28195a;
        long j10 = this.f28196b;
        Object obj = this.f28197c;
        switch (i10) {
            case 0:
                t0 this$0 = (t0) obj;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                this$0.f28267a.N(j10);
                return;
            default:
                h9.q this$02 = (h9.q) obj;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                h9.s0 s0Var = this$02.f15698i;
                if (s0Var != null) {
                    SharedPreferences sharedPreferences = s0Var.f15730a;
                    if (sharedPreferences != null) {
                        sharedPreferences.edit().putLong("block_registration_time", j10).apply();
                        return;
                    } else {
                        Intrinsics.k("sharedPreferences");
                        throw null;
                    }
                }
                Intrinsics.k("local");
                throw null;
        }
    }
}
