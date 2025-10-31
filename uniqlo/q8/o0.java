package q8;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class o0 implements yq.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28246a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t0 f28247b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f28248c;

    public /* synthetic */ o0(t0 t0Var, long j10, int i10) {
        this.f28246a = i10;
        this.f28247b = t0Var;
        this.f28248c = j10;
    }

    @Override // yq.a
    public final void run() {
        int i10 = this.f28246a;
        long j10 = this.f28248c;
        t0 this$0 = this.f28247b;
        switch (i10) {
            case 0:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                this$0.f28267a.B(j10);
                return;
            default:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                this$0.f28267a.W(j10);
                return;
        }
    }
}
