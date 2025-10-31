package q8;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class b0 implements yq.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28178a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t0 f28179b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f28180c;

    public /* synthetic */ b0(t0 t0Var, String str, int i10) {
        this.f28178a = i10;
        this.f28179b = t0Var;
        this.f28180c = str;
    }

    @Override // yq.a
    public final void run() {
        int i10 = this.f28178a;
        String token = this.f28180c;
        t0 this$0 = this.f28179b;
        switch (i10) {
            case 0:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(token, "$campaignNames");
                this$0.f28267a.I(token);
                return;
            default:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(token, "$token");
                this$0.f28267a.o(token);
                return;
        }
    }
}
