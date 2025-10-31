package q8;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class f0 implements yq.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28201a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t0 f28202b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f28203c;

    public /* synthetic */ f0(t0 t0Var, long j10, int i10) {
        this.f28201a = i10;
        this.f28202b = t0Var;
        this.f28203c = j10;
    }

    @Override // yq.a
    public final void run() {
        int i10 = this.f28201a;
        long j10 = this.f28203c;
        t0 this$0 = this.f28202b;
        switch (i10) {
            case 0:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                this$0.f28267a.Y(j10);
                return;
            default:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                this$0.f28267a.T(j10);
                return;
        }
    }
}
